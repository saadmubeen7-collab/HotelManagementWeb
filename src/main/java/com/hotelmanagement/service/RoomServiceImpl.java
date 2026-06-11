package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;
import com.hotelmanagement.repository.RoomRepository;
import com.hotelmanagement.repository.jdbc.RoomJDBCRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository = new RoomJDBCRepository();

    @Override
    public void addRoom(Room room) {
        roomRepository.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        List<Room> rooms = roomRepository.findAll();
        Collections.sort(rooms);
        return rooms;
    }

    @Override
    public List<Room> getAvailableRooms() {
        return roomRepository.findAll()
                .stream()
                .filter(room ->
                        room.getStatus()
                                == RoomStatus.AVAILABLE
                )
                .toList();
    }

    @Override
    public List<Room> sortRoomsByPrice() {
        return roomRepository.findAll()
                .stream()
                .sorted(
                        new RoomPriceComparator()
                )
                .toList();
    }

    @Override
    public Set<Room> getUniqueRooms() {
        return new TreeSet<>(roomRepository.findAll());
    }

    @Override
    public Room getMostExpensiveRoom() {
        return Collections.max(roomRepository.findAll(), new RoomPriceComparator());
    }

    @Override
    public Room getCheapestRoom() {

        return Collections.min(roomRepository.findAll(), new RoomPriceComparator());
    }

    @Override
    public void deleteRoom(Long roomId) {
        roomRepository.delete(roomId);
    }

    @Override
    public void updateRoom(Room room) {
        roomRepository.update(room);
    }

    @Override
    public List<Room> getRoomsByStatus(RoomStatus status) {

        return roomRepository.findByStatus(status);
    }
}