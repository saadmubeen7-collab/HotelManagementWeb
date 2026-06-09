package com.hotelmanagement.controller;

import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.BookingServiceImpl;
import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.service.RoomServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/customer/bookings/create")
public class BookingServlet
        extends HttpServlet {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomService roomService;

    @Override
    public void init() {

        bookingService =
                new BookingServiceImpl();

        roomService =
                new RoomServiceImpl();
    }

    @GetMapping("/spring/customer/bookings/create")
    public String showBookingForm(
            Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAllRooms()
        );

        return "customer/booking-form";
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        try {

            Long customerId =
                    Long.parseLong(
                            request.getParameter(
                                    "customerId"
                            )
                    );

            Long roomId =
                    Long.parseLong(
                            request.getParameter(
                                    "roomId"
                            )
                    );

            LocalDate checkIn =
                    LocalDate.parse(
                            request.getParameter(
                                    "checkInDate"
                            )
                    );

            LocalDate checkOut =
                    LocalDate.parse(
                            request.getParameter(
                                    "checkOutDate"
                            )
                    );

            bookingService.createBooking(
                    customerId,
                    roomId,
                    checkIn,
                    checkOut
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/customer/booking-success.jsp"
            ).forward(
                    request,
                    response
            );

        } catch (Exception e) {

            request.setAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            request.setAttribute(
                    "rooms",
                    roomService.getAllRooms()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/customer/booking-form.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }
}