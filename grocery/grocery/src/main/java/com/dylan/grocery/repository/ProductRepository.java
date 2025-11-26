package com.dylan.grocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.grocery.model.Product;

public interface  ProductRepository extends JpaRepository<Product, Integer>{


    
}
