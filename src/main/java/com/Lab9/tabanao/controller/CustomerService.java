package com.Lab9.tabanao.controller;


import com.Lab9.tabanao.entity.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@SuppressWarnings("ALL")
@Service
public class CustomerService {

    private final CustomerRepository repository;

    public <customerRepository> CustomerService(customerRepository repository) {
        this.repository = (com.Lab9.tabanao.controller.CustomerRepository) repository;
    }

    public Customer save() {
        return save(null);
    }

    public Customer save(Customer customer) {
        return repository.wait(customer);
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }
}