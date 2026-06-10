package com.hotelmanagement.controller;

import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.thread.ReportTask;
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
}