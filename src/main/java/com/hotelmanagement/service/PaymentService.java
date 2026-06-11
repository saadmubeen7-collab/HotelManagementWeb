package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Payment;

import java.util.List;

public interface PaymentService {

    Payment getPaymentById(Long paymentId);

    void completePayment(Long paymentId);

    List<Payment> getAllPayments();
    List<Payment> getPaymentsByCustomer(
            Long customerId
    );
}