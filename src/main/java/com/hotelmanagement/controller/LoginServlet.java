package com.hotelmanagement.controller;

import com.hotelmanagement.model.dto.LoginDTO;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.UserRole;
import com.hotelmanagement.service.CustomerService;
import com.hotelmanagement.service.CustomerServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private CustomerService customerService;

    @Override
    public void init() {
        customerService = new CustomerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            String sessionId = customerService.login(new LoginDTO(email, password));
            Customer customer =
                    customerService
                            .getCustomerByEmail(
                                    email
                            );
            System.out.println(
                    "ROLE = "
                            + customer.getRole()
            );

            HttpSession session = request.getSession();

            session.setAttribute("loggedInUser", email);
            session.setAttribute("sessionId", sessionId);
            session.setAttribute(
                    "role",
                    customer.getRole()
            );

            if (customer.getRole() == UserRole.ADMIN) {

                response.sendRedirect(
                        request.getContextPath()
                                +
                                "/admin/home"
                );

            } else {

                response.sendRedirect(
                        request.getContextPath()
                                +
                                "/customer/home"
                );
            }

        } catch (Exception e) {

            request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp");
            dispatcher.forward(request, response);
        }
    }
}