package com.Lab9.tabanao.repository;

import com.Lab9.tabanao.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceController extends JpaRepository<Invoice, Long> {
}