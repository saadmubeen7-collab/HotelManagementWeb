package com.hotelmanagement.service;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.RoomUnavailableException;
import com.hotelmanagement.model.entity.*;
import com.hotelmanagement.repository.BookingRepository;
import com.hotelmanagement.repository.CustomerRepository;
import com.hotelmanagement.repository.PaymentRepository;
import com.hotelmanagement.repository.RoomRepository;
import com.hotelmanagement.repository.jdbc.CustomerJDBCRepository;
import com.hotelmanagement.repository.jdbc.RoomJDBCRepository;
import com.hotelmanagement.repository.jpa.BookingJPARepository;
import com.hotelmanagement.repository.jpa.PaymentJPARepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository = new BookingJPARepository();
    private final PaymentRepository paymentRepository = new PaymentJPARepository();
    private final CustomerRepository customerRepository = new CustomerJDBCRepository();
    private final RoomRepository roomRepository = new RoomJDBCRepository();

    @Override
    public synchronized void createBooking(Long customerId, Long roomId, LocalDate checkIn, LocalDate checkOut) {

        if (checkOut.isBefore(checkIn)
                || checkOut.isEqual(checkIn)) {
            throw new BusinessException(
                    "Invalid booking dates"
            );
        }
        if (checkIn.isBefore(LocalDate.now())) {

            throw new BusinessException(
                    "Cannot create booking for past dates"
            );
        }
        Customer customer = customerRepository.findById(customerId)
                        .orElseThrow(() -> new BusinessException("Customer not found"));

        Room room = roomRepository.findById(roomId)
                        .orElseThrow(() -> new BusinessException("Room not found"));

        boolean available = bookingRepository.isRoomAvailable(roomId, checkIn, checkOut);

        if (!available) {
            throw new RoomUnavailableException("Room already booked");
        }

        Booking booking = new Booking(customer, room, checkIn, checkOut, BookingStatus.PENDING);
        bookingRepository.save(booking);

        long totalDays = ChronoUnit.DAYS.between(checkIn, checkOut);

        BigDecimal totalAmount = room.getPrice().multiply(BigDecimal.valueOf(totalDays));

        Payment payment = new Payment(booking, totalAmount, PaymentStatus.PENDING);
        paymentRepository.save(payment);
    }

    @Override
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @Override
    public List<Booking> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findBookingsByCustomer(customerId);
    }

    @Override
    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BusinessException("Booking not found"));
    }

    @Override
    public List<Booking> getPendingCheckIns(LocalDate checkInDate) {
        return bookingRepository.findBookingsByCheckInDate(checkInDate);
    }

    @Override
    public List<Booking> getPendingCheckOuts(LocalDate checkOutDate) {
        return bookingRepository.findBookingsByCheckOutDate(checkOutDate);
    }

    @Override
    public void updateBooking(Booking booking) {
        bookingRepository.update(booking);
    }

    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BusinessException("Booking not found"));

        booking.setBookingStatus(BookingStatus.CANCELLED);
        bookingRepository.update(booking);
    }

    @Override
    public void checkoutBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                        .orElseThrow(() -> new BusinessException("Booking not found"));

        booking.setBookingStatus(BookingStatus.CHECKED_OUT);
        bookingRepository.update(booking);
    }
}