package com.dylan.grocery.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.grocery.dto.product.response.ProductResponse;
import com.dylan.grocery.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productServ;

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProduct(Pageable pageable){
        return ResponseEntity.ok(productServ.getAllProduct(pageable));
    }
    
}
