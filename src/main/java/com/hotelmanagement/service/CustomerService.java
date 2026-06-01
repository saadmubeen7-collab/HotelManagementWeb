package com.hotelmanagement.service;

import com.hotelmanagement.model.dto.CustomerRegistrationDTO;
import com.hotelmanagement.model.dto.LoginDTO;
import com.hotelmanagement.model.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    void registerCustomer(CustomerRegistrationDTO dto);
    String login(LoginDTO dto);
    Optional<Customer> getCustomerById(Long customerId);
    List<Customer> getAllCustomers();
    void deleteCustomer(Long customerId);
    Customer getCustomerByEmail(String email);
}