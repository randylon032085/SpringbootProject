package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.sales.request.SalesCreateRequest;
import com.dylan.sweeandbutter3.dto.sales.response.SaleResponse;
import com.dylan.sweeandbutter3.services.SaleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sale")
public class SaleController {

    @Autowired
    private SaleService saleServ;

    @GetMapping
    public ResponseEntity<Page<SaleResponse>> getAllSales(Pageable pageable) {
        return ResponseEntity.ok(saleServ.getAllSales(pageable));
    }

    @PostMapping
    public ResponseEntity<SaleResponse> createSales(@Valid @RequestBody SalesCreateRequest salesCreateRequest) {
        SaleResponse createSale = saleServ.createSales(salesCreateRequest);
        return ResponseEntity.ok(createSale);

    }

}
