package com.bank.controller;

import com.bank.model.Customer;
import com.bank.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Home Page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Create Customer Page
    @GetMapping("/customer/create")
    public String createCustomerPage(Model model) {

        model.addAttribute("customer", new Customer());

        return "create_customer";
    }

    // Save Customer
    @PostMapping("/customer/save")
    public String saveCustomer(@ModelAttribute Customer customer) {

        customerService.saveCustomer(customer);

        return "redirect:/customer/create?success";
    }

    // View Customers
    @GetMapping("/customers")
    public String customers(Model model) {

        model.addAttribute(
                "customers",
                customerService.getAllCustomers()
        );

        return "customers";
    }

}