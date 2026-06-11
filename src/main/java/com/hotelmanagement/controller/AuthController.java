package com.hotelmanagement.controller;

import com.hotelmanagement.model.dto.CustomerRegistrationDTO;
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

    @GetMapping("/login")
    public String showLoginPage() {

        return "auth/login";
    }

    @PostMapping("/login")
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
            System.out.println("EMAIL = " + email);
            System.out.println("ROLE = " + customer.getRole());

            session.setAttribute(
                    "loggedInUser",
                    email
            );
            session.setAttribute(
                    "customerId",
                    customer.getCustomerId()
            );

            session.setAttribute(
                    "sessionId",
                    sessionId
            );

            session.setAttribute(
                    "role",
                    customer.getRole()
            );

            if (customer.getRole() == UserRole.ADMIN) {

                return "redirect:/spring/admin/home";
            }

            if (customer.getRole() == UserRole.RECEPTIONIST) {

                return "redirect:/spring/reception/dashboard";
            }

            return "redirect:/spring/customer/home";

        } catch (Exception e) {

            model.addAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "auth/login";
        }
    }

    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        if (session != null) {

            session.invalidate();
        }

        return "redirect:/spring/login";
    }

    @GetMapping("/register")

    public String showRegisterPage() {

        return "auth/register";

    }

    @PostMapping("/register")

    public String registerCustomer(

            @RequestParam String name,

            @RequestParam String email,

            @RequestParam String phone,

            @RequestParam String password,

            Model model) {
        System.out.println("REGISTER CONTROLLER HIT");
        try {

            CustomerRegistrationDTO dto =

                    new CustomerRegistrationDTO(

                            name,

                            email,

                            phone,

                            password

                    );
            System.out.println("REGISTER CONTROLLER HIT");
            customerService.registerCustomer(dto);
            System.out.println("REDIRECTING TO /spring/login");
            return "redirect:/spring/login";

        } catch (Exception e) {

            model.addAttribute(

                    "errorMessage",

                    e.getMessage()

            );

            return "auth/register";

        }

    }
    @GetMapping("/test")

    public String test() {

        System.out.println("AUTH CONTROLLER HIT");

        return "auth/login";

    }
}
