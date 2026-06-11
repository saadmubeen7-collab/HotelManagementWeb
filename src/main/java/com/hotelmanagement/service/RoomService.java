package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;

import java.util.List;
import java.util.Set;

public interface RoomService {
    void addRoom(Room room);
    List<Room> getAllRooms();
    List<Room> getAvailableRooms();
    List<Room> sortRoomsByPrice();
    Set<Room> getUniqueRooms();
    Room getMostExpensiveRoom();
    Room getCheapestRoom();
    void deleteRoom(Long roomId);
    void updateRoom(Room room);
    List<Room> getRoomsByStatus(RoomStatus status);
}