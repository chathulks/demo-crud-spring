package edu.eshop.service;

import edu.eshop.dto.Customer;

import java.util.ArrayList;

public interface CustomerService {
    void newCustomer(Customer customer);
    ArrayList<Customer> getAll(String address);
}
