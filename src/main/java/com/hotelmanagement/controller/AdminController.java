package com.hotelmanagement.controller;

import com.hotelmanagement.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;
import com.hotelmanagement.model.entity.RoomType;
import com.hotelmanagement.service.RoomService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class AdminController {

    @Autowired
    private RoomService roomService;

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

            e.printStackTrace();

            model.addAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            return "admin/add-room";
        }
    }
    @GetMapping("/admin/home")
    public String adminHome() {
        System.out.println("ADMIN HOME HIT");
        return "admin/admin-home";
    }
}