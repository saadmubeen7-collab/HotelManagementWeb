package com.hotelmanagement.controller;

import com.hotelmanagement.model.dto.CustomerRegistrationDTO;
import com.hotelmanagement.service.CustomerService;
import com.hotelmanagement.service.CustomerServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    private CustomerService customerService;

    @Override
    public void init() {
        customerService = new CustomerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {

            CustomerRegistrationDTO dto = new CustomerRegistrationDTO(request.getParameter("name"), request.getParameter("email"), request.getParameter("phone"), request.getParameter("password"));
            customerService.registerCustomer(dto);
            response.sendRedirect(request.getContextPath() + "/login");

        } catch (Exception e) {

            request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp");
            dispatcher.forward(request, response);
        }
    }
}