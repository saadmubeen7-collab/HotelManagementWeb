package com.hotelmanagement.controller;

import com.hotelmanagement.model.dto.LoginDTO;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.UserRole;
import com.hotelmanagement.service.CustomerService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/spring/login")
    public String showLoginPage() {

        return "auth/login";
    }

    @PostMapping("/spring/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        try {

            String sessionId =
                    customerService.login(
                            new LoginDTO(
                                    email,
                                    password
                            )
                    );

            Customer customer =
                    customerService
                            .getCustomerByEmail(email);

            session.setAttribute(
                    "loggedInUser",
                    email
            );

            session.setAttribute(
                    "sessionId",
                    sessionId
            );

            session.setAttribute(
                    "role",
                    customer.getRole()
            );

            if (
                    customer.getRole()
                            ==
                            UserRole.ADMIN
            ) {

                return "redirect:/admin/home";
            }

            return "redirect:/customer/home";

        } catch (Exception e) {

            model.addAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "auth/login";
        }
    }

    @GetMapping("/spring/logout")
    public String logout(
            HttpSession session) {

        if (session != null) {

            session.invalidate();
        }

        return "redirect:/login";
    }
}
