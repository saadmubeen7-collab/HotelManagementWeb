package com.hotelmanagement.repository;

import com.hotelmanagement.model.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    void save(Customer customer);
    Optional<Customer> findById(Long customerId);
    Optional<Customer> findByEmail(String email);
    List<Customer> findAll();
    void update(Customer customer);
    void delete(Long customerId);
}