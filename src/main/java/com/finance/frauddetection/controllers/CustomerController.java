package com.finance.frauddetection.controllers;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.services.CustomerService;
import com.finance.frauddetection.services.FraudDetectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private CustomerService customerService;

    public CustomerController(  CustomerService customerService) {
        this.customerService = customerService;

    }


    @GetMapping()
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping()
    public void addCustomer(Customer customer) {
        customerService.addCustomer(customer);
    }
    @DeleteMapping
    public void deleteCustomer(@RequestParam int id) {
        customerService.deleteCustomer(id);
    }

}
