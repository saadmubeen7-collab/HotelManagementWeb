package com.hotelmanagement.controller;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;
import com.hotelmanagement.model.entity.RoomType;
import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.service.RoomServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin/rooms/add")
public class AddRoomServlet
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

        request.getRequestDispatcher(
                "/WEB-INF/views/admin/add-room.jsp"
        ).forward(
                request,
                response
        );
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        try {

            Room room =
                    new Room(
                            request.getParameter(
                                    "roomNumber"
                            ),

                            RoomType.valueOf(
                                    request.getParameter(
                                            "roomType"
                                    )
                            ),

                            new BigDecimal(
                                    request.getParameter(
                                            "price"
                                    )
                            ),

                            RoomStatus.AVAILABLE
                    );

            roomService.addRoom(room);

            response.sendRedirect(
                    request.getContextPath()
                            + "/admin/rooms"
            );;

        } catch (Exception e) {

            request.setAttribute(
                    "errorMessage",
                    e.getMessage()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin/add-room.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }
}