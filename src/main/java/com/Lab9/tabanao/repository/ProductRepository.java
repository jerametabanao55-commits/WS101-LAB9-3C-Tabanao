package com.Lab9.tabanao.repository;

import com.Lab9.tabanao.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
