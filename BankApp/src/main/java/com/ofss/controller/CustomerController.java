package com.ofss.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ofss.model.Customer;
import com.ofss.service.CustomerService;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // API 1: List all customers
    @GetMapping("/customers")
    public List<Customer> listAllCustomers() {
        return customerService.listCustomers();
    }

    // API 2: Get customer by ID
    @GetMapping("/customers/id/{customerId}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable int customerId) {
        Customer customer = customerService.getCustomerById(customerId);
        return ResponseEntity.ok(customer);
    }

    // API 3: Add a new customer(POST)
    @PostMapping("/customers")
    public ResponseEntity<String> addACustomer(@RequestBody Customer customer) {
        customerService.addACustomer(customer);
        return ResponseEntity.ok("Customer added successfully!");
    }

    // API 4: Complete update (PUT) customer
    @PutMapping("/customers/{customerId}")
    public ResponseEntity<Object> updateCustomer(
            @PathVariable int customerId,
            @RequestBody Customer customerDetails) {
        return customerService.updateCustomer(customerId, customerDetails);
    }

    // API 5: Partial update (PATCH) customer
    @PatchMapping("/customers/id/{id}")
    public ResponseEntity<Object> patchCustomer(@PathVariable("id") int customerId, @RequestBody Customer updatedCustomer) {
        return customerService.patchCustomerById(customerId, updatedCustomer);
    }
}
