package com.hotelmanagement.service;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.entity.PaymentStatus;
import com.hotelmanagement.repository.PaymentRepository;
import com.hotelmanagement.repository.jpa.PaymentJPARepository;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.BookingStatus;
import com.hotelmanagement.repository.BookingRepository;
import com.hotelmanagement.repository.jpa.BookingJPARepository;


import java.util.List;

public class PaymentServiceImpl
        implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentServiceImpl() {

        this.paymentRepository =
                new PaymentJPARepository();

        this.bookingRepository =
                new BookingJPARepository();
    }

    @Override
    public Payment getPaymentById(
            Long paymentId) {

        return paymentRepository
                .findById(paymentId)
                .orElseThrow(
                        () ->
                                new BusinessException(
                                        "Payment not found"
                                )
                );
    }

    @Override
    public void completePayment(
            Long paymentId) {

        Payment payment =
                paymentRepository
                        .findById(paymentId)
                        .orElseThrow(
                                () ->
                                        new BusinessException(
                                                "Payment not found"
                                        )
                        );

        payment.setPaymentStatus(
                PaymentStatus.COMPLETED
        );

        Booking booking =
                payment.getBooking();

        booking.setBookingStatus(
                BookingStatus.CONFIRMED
        );

        bookingRepository.update(
                booking
        );

        paymentRepository.update(
                payment
        );
    }

    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }
    @Override
    public List<Payment> getPaymentsByCustomer(
            Long customerId) {

        return paymentRepository
                .findByCustomerId(
                        customerId
                );
    }
}