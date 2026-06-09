package com.hotelmanagement.controller;

import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.RoomService;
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
    public String showBookingForm(
            Model model) {

        System.out.println("SPRING BOOKING GET HIT");
        model.addAttribute(
                "rooms",
                roomService.getAllRooms()
        );

        return "customer/booking-form";
    }
    @PostMapping("/customer/bookings/create")
    public String createBooking(

            @RequestParam("customerId")
            Long customerId,

            @RequestParam("roomId")
            Long roomId,

            @RequestParam("checkInDate")
            String checkInDate,

            @RequestParam("checkOutDate")
            String checkOutDate,

            Model model) {

        System.out.println("================================");
        System.out.println("CREATE BOOKING HIT");
        System.out.println("customerId = " + customerId);
        System.out.println("roomId = " + roomId);
        System.out.println("checkInDate = " + checkInDate);
        System.out.println("checkOutDate = " + checkOutDate);
        System.out.println("================================");
        try {
            System.out.println("CALLING BOOKING SERVICE");
            bookingService.createBooking(

                    customerId,

                    roomId,

                    LocalDate.parse(
                            checkInDate
                    ),

                    LocalDate.parse(
                            checkOutDate
                    )
            );
            System.out.println("BOOKING CREATED SUCCESSFULLY");

            return "customer/booking-success";

        } catch (Exception e) {

            e.printStackTrace();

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
}