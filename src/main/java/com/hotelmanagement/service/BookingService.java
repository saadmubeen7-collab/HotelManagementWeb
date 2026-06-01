package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Booking;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    void createBooking(Long customerId, Long roomId, LocalDate checkIn,LocalDate checkOut);
    List<Booking> getAllBookings();
    void cancelBooking(Long bookingId);
    void checkoutBooking(Long bookingId);
}