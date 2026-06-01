package com.hotelmanagement.repository;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    void save(Room room);
    Optional<Room> findById(Long roomId);
    Optional<Room> findByRoomNumber(String roomNumber);
    List<Room> findAll();
    List<Room> findByStatus(RoomStatus status);
    void update(Room room);
    void delete(Long roomId);
}