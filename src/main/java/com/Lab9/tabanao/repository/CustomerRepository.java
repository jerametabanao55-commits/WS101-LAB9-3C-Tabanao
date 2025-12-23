package com.Lab9.tabanao.repository;

import com.Lab9.tabanao.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
