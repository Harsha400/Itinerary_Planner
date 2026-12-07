package com.harsh.backend.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsh.backend.model.Customer;

import com.harsh.backend.repository.CustomerRepository;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email){
        return customerRepository.findByEmail(email);
    }

}
