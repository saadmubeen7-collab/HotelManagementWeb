package com.hotelmanagement.controller;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.thread.ReportTask;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class CustomerController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomService roomService;

    @GetMapping("/customer/home")
    public String home() {

        return "customer/home";
    }

    @GetMapping("/customer/bookings/create")
    public String showBookingForm(Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAllRooms()
        );

        return "customer/booking-form";
    }

    @GetMapping("/customer/bookings")
    public String myBookings(
            HttpSession session,
            Model model) {

        Long customerId =
                (Long) session.getAttribute(
                        "customerId"
                );

        model.addAttribute(
                "bookings",
                bookingService.getBookingsByCustomer(customerId)
        );

        model.addAttribute(
                "customerId",
                customerId
        );

        return "customer/my-bookings";
    }

    @GetMapping("/customer/bookings/history")
    public String bookingHistory(
            HttpSession session,
            Model model) {

        Long customerId =
                (Long) session.getAttribute(
                        "customerId"
                );

        model.addAttribute(
                "bookings",
                bookingService.getBookingsByCustomer(customerId)
        );

        model.addAttribute(
                "customerId",
                customerId
        );

        return "customer/booking-history";
    }

    @GetMapping("/customer/bookings/status")
    public String bookingStatus(
            @RequestParam("bookingId") Long bookingId,
            HttpSession session,
            Model model)  {

        var booking =
                bookingService.getBookingById(
                        bookingId
                );
        Long customerId =
                (Long) session.getAttribute(
                        "customerId"
                );

        if (
                !booking.getCustomer()
                        .getCustomerId()
                        .equals(customerId)
        ) {

            return "errors/403";
        }
        model.addAttribute("booking", booking);
        return "customer/booking-status";
    }

    @PostMapping("/customer/bookings/cancel")
    public String cancelBooking(
            @RequestParam("bookingId") Long bookingId,
            @RequestParam(value = "customerId", required = false) Long customerId,
            HttpSession session) {

        Booking booking =
                bookingService.getBookingById(
                        bookingId
                );

        Long loggedInCustomerId =
                (Long) session.getAttribute(
                        "customerId"
                );

        if (
                !booking.getCustomer()
                        .getCustomerId()
                        .equals(loggedInCustomerId)
        ) {

            return "errors/403";
        }

        bookingService.cancelBooking(
                bookingId
        );

        if (customerId != null) {

            return "redirect:/spring/customer/bookings";
        }

        return "redirect:/spring/customer/home";
    }

    @PostMapping("/customer/bookings/create")
    public String createBooking(

            @RequestParam Long customerId,
            @RequestParam Long roomId,
            @RequestParam String checkInDate,
            @RequestParam String checkOutDate,
            Model model) {

        try {

            bookingService.createBooking(
                    customerId,
                    roomId,
                    LocalDate.parse(checkInDate),
                    LocalDate.parse(checkOutDate)
            );

            return "customer/booking-success";

        } catch (Exception e) {

            model.addAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            model.addAttribute(
                    "rooms",
                    roomService.getAllRooms()
            );

            return "customer/booking-form";
        }
    }
    @GetMapping("/customer/reports/async")
    public String asyncReport(
            Model model) {

        System.out.println("ASYNC REPORT HIT");
        Thread thread =
                new Thread(
                        new ReportTask()
                );

        thread.start();

        model.addAttribute(
                "message",
                "Report generation started in background."
        );

        return "customer/async-report";
    }
    @GetMapping("/customer/test")
    public String test() {

        throw new BusinessException(
                "Global Exception Handler Working"
        );
    }
}