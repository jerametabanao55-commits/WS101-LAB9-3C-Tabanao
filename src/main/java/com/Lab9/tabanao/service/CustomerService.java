package com.Lab9.tabanao.service;

import com.Lab9.tabanao.entity.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final com.Lab9.tabanao.repository.CustomerRepository repo;

    public CustomerService(com.Lab9.tabanao.repository.CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer save(Customer customer) {
        return repo.save(customer);
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }
}