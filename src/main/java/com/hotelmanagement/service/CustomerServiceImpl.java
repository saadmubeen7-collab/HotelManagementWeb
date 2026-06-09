package com.hotelmanagement.service;
import com.hotelmanagement.model.entity.UserRole;
import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.InvalidCredentialException;
import com.hotelmanagement.model.dto.CustomerRegistrationDTO;
import com.hotelmanagement.model.dto.LoginDTO;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.repository.CustomerRepository;
import com.hotelmanagement.repository.jdbc.CustomerJDBCRepository;
import com.hotelmanagement.service.CustomerService;
import com.hotelmanagement.service.SessionManager;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository = new CustomerJDBCRepository();

    private final Predicate<String> emailValidator = email -> email != null && email.contains("@") && email.contains(".");

    @Override
    public void registerCustomer(CustomerRegistrationDTO dto) {

        validateRegistration(dto);

        Optional<Customer> existingCustomer = customerRepository.findByEmail(dto.email());

        if (existingCustomer.isPresent()) {
            throw new BusinessException("Email already registered");
        }

        Customer customer = new Customer(dto.name(), dto.email(), dto.phone(), dto.password(), UserRole.CUSTOMER);
        customerRepository.save(customer);
    }

    @Override
    public String login(LoginDTO dto) {
        Customer customer = customerRepository.findByEmail(dto.email()).orElseThrow(() -> new InvalidCredentialException("Invalid Email"));

        if (!customer.getPassword().equals(dto.password())) {
            throw new InvalidCredentialException("Invalid Password");
        }
        return SessionManager.createSession(customer);
    }

    @Override
    public Optional<Customer> getCustomerById(Long customerId) {
        return customerRepository.findById(customerId);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll().stream().toList();
    }

    @Override
    public void deleteCustomer(Long customerId) {
        customerRepository.delete(customerId);
    }

    private void validateRegistration(CustomerRegistrationDTO dto) {

        if (dto.name() == null || dto.name().isBlank()) {
            throw new BusinessException("Name cannot be empty");
        }
        if (!emailValidator.test(dto.email())) {
            throw new BusinessException("Invalid Email Format");
        }
        if (dto.password() == null || dto.password().length() < 4) {
            throw new BusinessException("Password must contain minimum 4 characters");
        }
    }
    @Override
    public Customer getCustomerByEmail(
            String email
    ) {

        return customerRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new BusinessException(
                                "Customer not found"
                        )
                );
    }
}