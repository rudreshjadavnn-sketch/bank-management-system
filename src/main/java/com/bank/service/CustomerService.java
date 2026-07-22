package com.bank.service;

import com.bank.model.Customer;
import com.bank.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Save Customer
    public Customer saveCustomer(Customer customer) {

        if (customerRepository.existsByCustomerCode(customer.getCustomerCode())) {
            throw new RuntimeException("Customer Code Already Exists.");
        }

        return customerRepository.save(customer);
    }

    // Get All Customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get Customer by ID
    public Customer getCustomerById(Integer id) {

        Optional<Customer> customer = customerRepository.findById(id);

        return customer.orElse(null);
    }

    // Get Customer by Code
    public Customer getCustomerByCode(String customerCode) {

        Optional<Customer> customer =
                customerRepository.findByCustomerCode(customerCode);

        return customer.orElse(null);
    }

    // Update Customer
    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Delete Customer
    public void deleteCustomer(Integer id) {
        customerRepository.deleteById(id);
    }

}