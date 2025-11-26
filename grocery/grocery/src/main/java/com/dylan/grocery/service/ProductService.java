package com.dylan.grocery.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.grocery.dto.product.response.ProductResponse;
import com.dylan.grocery.repository.ProductRepository;
import com.dylan.grocery.util.ProductMapper;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Transactional(readOnly=true)
    public Page<ProductResponse> getAllProduct(Pageable pageable){
        return productRepo.findAll(pageable).map(ProductMapper::toDto);
    }
   
    
}
