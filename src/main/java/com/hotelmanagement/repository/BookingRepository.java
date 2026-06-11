package com.hotelmanagement.repository;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.BookingStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    void save(Booking booking);
    Optional<Booking> findById(Long bookingId);
    List<Booking> findAll();
    List<Booking> findBookingsByRoom(Long roomId);
    List<Booking> findBookingsByStatus(BookingStatus status);
    List<Booking> findBookingsByCustomer(Long customerId);
    boolean isRoomAvailable(Long roomId, LocalDate checkIn, LocalDate checkOut);
    void update(Booking booking);
    void delete(Long bookingId);
    List<Booking> findBookingsByCheckInDate(LocalDate checkInDate);
    List<Booking> findBookingsByCheckOutDate(LocalDate checkOutDate);
}