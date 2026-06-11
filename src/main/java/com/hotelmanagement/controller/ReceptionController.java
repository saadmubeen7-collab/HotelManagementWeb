package com.hotelmanagement.controller;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.BookingStatus;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;
import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ReceptionController {

    @Autowired
    private BookingService bookingService;
    @Autowired
    private RoomService roomService;

    @GetMapping("/reception/dashboard")
    public String dashboard(Model model) {

        LocalDate today = LocalDate.now();

        List<Booking> todayCheckIns = bookingService.getPendingCheckIns(today);
        List<Booking> todayCheckOuts = bookingService.getPendingCheckOuts(today);

        model.addAttribute("todayCheckIns", todayCheckIns);
        model.addAttribute("todayCheckOuts", todayCheckOuts);
        model.addAttribute("checkInsCount", todayCheckIns.size());
        model.addAttribute("checkOutsCount", todayCheckOuts.size());
        model.addAttribute("totalToday", todayCheckIns.size() + todayCheckOuts.size());

        model.addAttribute(
                "occupiedRooms",
                roomService.getRoomsByStatus(
                        RoomStatus.OCCUPIED
                ).size()
        );

        model.addAttribute(
                "availableRooms",
                roomService.getRoomsByStatus(
                        RoomStatus.AVAILABLE
                ).size()
        );
        return "reception/dashboard";
    }

    @GetMapping("/reception/checkins")
    public String pendingCheckIns(Model model) {

        LocalDate today = LocalDate.now();
        List<Booking> bookings = bookingService.getPendingCheckIns(today);

        model.addAttribute("bookings", bookings);
        model.addAttribute("checkInDate", today);

        return "reception/pending-checkins";
    }

    @GetMapping("/reception/checkouts")
    public String pendingCheckOuts(Model model) {

        LocalDate today = LocalDate.now();
        List<Booking> bookings = bookingService.getPendingCheckOuts(today);

        model.addAttribute("bookings", bookings);
        model.addAttribute("checkOutDate", today);

        return "reception/pending-checkouts";
    }

    @PostMapping("/reception/checkin")
    public String performCheckIn(
            @RequestParam("bookingId") Long bookingId) {

        try {

            Booking booking =
                    bookingService.getBookingById(
                            bookingId
                    );

            booking.setBookingStatus(
                    BookingStatus.CHECKED_IN
            );

            bookingService.updateBooking(
                    booking
            );

            Room room = booking.getRoom();



            room.setStatus(RoomStatus.OCCUPIED);

            roomService.updateRoom(room);



            System.out.println(
                    "Check-in completed for booking: "
                            + bookingId
            );

        } catch (Exception e) {

            System.out.println(
                    "Error during check-in: "
                            + e.getMessage()
            );
        }

        return "redirect:/spring/reception/checkins";
    }

    @PostMapping("/reception/checkout")
    public String performCheckOut(
            @RequestParam("bookingId") Long bookingId) {

        try {

            Booking booking =
                    bookingService.getBookingById(
                            bookingId
                    );

            booking.setBookingStatus(
                    BookingStatus.CHECKED_OUT
            );

            bookingService.updateBooking(
                    booking
            );

            Room room =
                    booking.getRoom();

            room.setStatus(
                    RoomStatus.AVAILABLE
            );

            roomService.updateRoom(
                    room
            );

            System.out.println(
                    "Check-out completed for booking: "
                            + bookingId
            );

        } catch (Exception e) {

            System.out.println(
                    "Error during check-out: "
                            + e.getMessage()
            );
        }

        return "redirect:/spring/reception/checkouts";
    }
}

