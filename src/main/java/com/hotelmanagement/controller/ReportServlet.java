package com.hotelmanagement.controller;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.BookingStatus;
import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.BookingServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/customer/reports/bookings")
public class ReportServlet
        extends HttpServlet {

    private BookingService bookingService;

    @Override
    public void init() {

        bookingService =
                new BookingServiceImpl();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        List<Booking> bookings =
                bookingService.getAllBookings();

        long confirmed =
                bookings.stream()
                        .filter(
                                booking ->
                                        booking.getBookingStatus()
                                                ==
                                                BookingStatus.CONFIRMED
                        )
                        .count();

        long cancelled =
                bookings.stream()
                        .filter(
                                booking ->
                                        booking.getBookingStatus()
                                                ==
                                                BookingStatus.CANCELLED
                        )
                        .count();

        request.setAttribute(
                "bookings",
                bookings
        );

        request.setAttribute(
                "totalBookings",
                bookings.size()
        );

        request.setAttribute(
                "confirmedBookings",
                confirmed
        );

        request.setAttribute(
                "cancelledBookings",
                cancelled
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/report.jsp"
        ).forward(
                request,
                response
        );
    }
}