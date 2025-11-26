package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.supplier.request.SupplierCreateRequest;
import com.dylan.sweeandbutter3.dto.supplier.response.SupplierResponse;
import com.dylan.sweeandbutter3.services.SupplierService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping
    public ResponseEntity<SupplierResponse> createSupplier(
            @Valid @RequestBody SupplierCreateRequest supplierCreateRequest) {
        SupplierResponse createSupplier = supplierService.createSupplier(supplierCreateRequest);
        return ResponseEntity.ok(createSupplier);

    }
}
