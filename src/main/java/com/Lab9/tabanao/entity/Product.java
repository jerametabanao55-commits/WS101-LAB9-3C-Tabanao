package com.Lab9.tabanao.entity;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    private String name;
    private double price;

    @ManyToMany(mappedBy = "products")
    private List<com.Lab9.tabanao.entity.Invoice> invoices;

    public void setId(Long id) {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}