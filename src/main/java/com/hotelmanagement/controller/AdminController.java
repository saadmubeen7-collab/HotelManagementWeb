package com.hotelmanagement.controller;

import com.hotelmanagement.model.entity.*;
import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/admin/rooms")
    public String rooms(
            Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAllRooms()
        );

        return "admin/room-list";
    }
    @GetMapping("/admin/rooms/add")
    public String showAddRoomForm() {

        System.out.println("GET METHOD HIT");

        return "admin/add-room";
    }

    @PostMapping("/admin/rooms/add")
    public String addRoom(
            @RequestParam("roomNumber") String roomNumber,
            @RequestParam("roomType") String roomType,
            @RequestParam("price") String price,
            Model model) {

        try {

            System.out.println("roomNumber = " + roomNumber);
            System.out.println("roomType = " + roomType);
            System.out.println("price = " + price);

            Room room =
                    new Room(
                            roomNumber,
                            RoomType.valueOf(roomType),
                            new BigDecimal(price),
                            RoomStatus.AVAILABLE
                    );

            roomService.addRoom(room);

            return "redirect:/spring/admin/rooms";
        } catch (Exception e) {
            System.out.println("Error adding room: " + e.getMessage());
            model.addAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "admin/add-room";
        }
    }

    @GetMapping("/admin/rooms/edit")
    public String showEditRoomForm(@RequestParam("roomId") Long roomId, Model model) {
        var rooms = roomService.getAllRooms();
        var optional = rooms.stream().filter(r -> r.getRoomId().equals(roomId)).findFirst();
        if (optional.isPresent()) {
            model.addAttribute("room", optional.get());
            model.addAttribute("roomTypes", RoomType.values());
            model.addAttribute("roomStatuses", RoomStatus.values());
            return "admin/edit-room";
        }
        return "redirect:/spring/admin/rooms";
    }

    @PostMapping("/admin/rooms/edit")
    public String editRoom(
            @RequestParam("roomId") Long roomId,
            @RequestParam("roomNumber") String roomNumber,
            @RequestParam("roomType") String roomType,
            @RequestParam("price") String price,
            @RequestParam("status") String status,
            Model model) {

        try {
            Room room = new Room();
            room.setRoomId(roomId);
            room.setRoomNumber(roomNumber);
            room.setRoomType(RoomType.valueOf(roomType));
            room.setPrice(new java.math.BigDecimal(price));
            room.setStatus(RoomStatus.valueOf(status));

            roomService.updateRoom(room);
            return "redirect:/spring/admin/rooms";
        } catch (Exception e) {
            System.out.println("Error editing room: " + e.getMessage());
            model.addAttribute("errorMessage", e.getMessage());
            return "admin/edit-room";
        }
    }

    @PostMapping("/admin/rooms/delete")
    public String deleteRoom(@RequestParam("roomId") Long roomId) {
        roomService.deleteRoom(roomId);
        return "redirect:/spring/admin/rooms";
    }

    @PostMapping("/admin/rooms/status")
    public String updateRoomStatus(@RequestParam("roomId") Long roomId,
                                   @RequestParam("status") String status) {

        var optional = roomService.getAllRooms().stream().filter(r -> r.getRoomId().equals(roomId)).findFirst();
        if (optional.isPresent()) {
            Room room = optional.get();
            room.setStatus(RoomStatus.valueOf(status));
            roomService.updateRoom(room);
        }
        return "redirect:/spring/admin/rooms";
    }
    @GetMapping("/admin/home")
    public String adminHome(
            Model model) {

        model.addAttribute(
                "totalRooms",
                roomService.getAllRooms().size()
        );

        model.addAttribute(
                "availableRooms",
                roomService.getRoomsByStatus(
                        RoomStatus.AVAILABLE
                ).size()
        );

        model.addAttribute(
                "occupiedRooms",
                roomService.getRoomsByStatus(
                        RoomStatus.OCCUPIED
                ).size()
        );

        System.out.println(
                "ADMIN HOME HIT"
        );

        return "admin/admin-home";
    }
    @GetMapping("/admin/reports/bookings")
    public String bookingReport(Model model) {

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

        model.addAttribute(
                "bookings",
                bookings
        );

        model.addAttribute(
                "totalBookings",
                bookings.size()
        );

        model.addAttribute(
                "confirmedBookings",
                confirmed
        );

        model.addAttribute(
                "cancelledBookings",
                cancelled
        );

        return "admin/report";
    }
}