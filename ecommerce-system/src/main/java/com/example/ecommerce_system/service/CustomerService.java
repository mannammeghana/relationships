
package com.example.ecommerce_system.service;

import com.example.ecommerce_system.model.Customer;
import com.example.ecommerce_system.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Create new customer
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Find customer by email
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    // Find customer by id
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
}
