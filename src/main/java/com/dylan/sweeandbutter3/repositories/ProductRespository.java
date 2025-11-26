package com.dylan.sweeandbutter3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.Product;

public interface ProductRespository extends JpaRepository<Product, Integer> {

}
