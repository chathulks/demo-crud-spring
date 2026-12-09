package edu.eshop.controller;

import edu.eshop.dto.Customer;
import edu.eshop.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@CrossOrigin
@AllArgsConstructor
@RequestMapping("/customer")
@RestController

@Slf4j
public class CustomerController {

    final CustomerService service;

    @PostMapping()
    void newCustomer(@RequestBody Customer customer){
        log.info(customer.toString());
        service.newCustomer(customer);
    }

    @GetMapping("/all-customer")
    public ArrayList<Customer> getAll(@RequestParam(required = false, name = "address") String address){
        return service.getAll(address);
    }

}
