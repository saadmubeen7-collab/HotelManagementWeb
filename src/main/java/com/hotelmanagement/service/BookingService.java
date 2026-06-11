package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Booking;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    void createBooking(Long customerId, Long roomId, LocalDate checkIn,LocalDate checkOut);
    List<Booking> getAllBookings();
    List<Booking> getBookingsByCustomer(Long customerId);
    Booking getBookingById(Long bookingId);
    List<Booking> getPendingCheckIns(LocalDate checkInDate);
    List<Booking> getPendingCheckOuts(LocalDate checkOutDate);
    void updateBooking(Booking booking);
    void cancelBooking(Long bookingId);
    void checkoutBooking(Long bookingId);
}