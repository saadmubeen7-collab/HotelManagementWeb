package com.hotelmanagement.repository;

import com.hotelmanagement.model.entity.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    void save(Payment payment);
    Optional<Payment> findById(Long paymentId);
    List<Payment> findAll();
    void update(Payment payment);
    List<Payment> findByCustomerId(Long customerId);
}