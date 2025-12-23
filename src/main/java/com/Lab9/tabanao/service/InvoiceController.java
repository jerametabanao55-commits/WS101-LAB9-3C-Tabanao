package com.Lab9.tabanao.service;

import com.Lab9.tabanao.controller.InvoiceService;
import com.Lab9.tabanao.entity.Invoice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public Invoice create(@RequestParam Long customerId,
                          @RequestBody List<Long> productIds) {
        return service.createInvoice(customerId, productIds);
    }
}
