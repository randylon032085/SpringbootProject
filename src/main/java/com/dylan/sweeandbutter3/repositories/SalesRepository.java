package com.dylan.sweeandbutter3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.Sales;

public interface SalesRepository extends JpaRepository<Sales, Integer> {

}
