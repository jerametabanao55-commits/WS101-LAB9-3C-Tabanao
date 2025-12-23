package com.Lab9.tabanao.controller;

import com.Lab9.tabanao.entity.Product;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public Class<? extends ProductService> getAll() {
        return service.getClass();
    }

    @PostMapping
    public Product save(@RequestBody Product product) {
        return service.save(product);
    }
}