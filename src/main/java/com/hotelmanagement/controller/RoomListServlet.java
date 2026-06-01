package com.hotelmanagement.controller;

import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.service.RoomServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/rooms")
public class RoomListServlet
        extends HttpServlet {

    private RoomService roomService;

    @Override
    public void init() {

        roomService =
                new RoomServiceImpl();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        try {

            System.out.println("RoomListServlet started");

            request.setAttribute(
                    "rooms",
                    roomService.getAllRooms()
            );

            System.out.println("Rooms fetched");

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin/room-list.jsp"
            ).forward(
                    request,
                    response
            );

        } catch (Exception e) {

            e.printStackTrace();

            throw new ServletException(e);
        }
    }
}