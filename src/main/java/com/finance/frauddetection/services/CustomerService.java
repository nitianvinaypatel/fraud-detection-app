package com.finance.frauddetection.services;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.model.Transaction;
import com.finance.frauddetection.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    //get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.getAll();
    }
    // add customer methods

    public void addCustomer(Customer customer) {
        customerRepository.addCustomer(customer);
    }

    //get customer by id methods
    public Customer getCustomerById(int id) {
        return customerRepository.getCustomerById(id);
    }

    // delete customer methods
    public void deleteCustomer(int id) {
        customerRepository.deleteCustomer(id);
    }

}
