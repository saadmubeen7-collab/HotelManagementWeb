package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Room;

import java.util.Comparator;

public class RoomPriceComparator implements Comparator<Room> {

    @Override
    public int compare(Room room1, Room room2) {

        return room1.getPrice().compareTo(room2.getPrice());
    }
}