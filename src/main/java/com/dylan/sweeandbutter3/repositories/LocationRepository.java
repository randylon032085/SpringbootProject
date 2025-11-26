package com.dylan.sweeandbutter3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.Location;

public interface  LocationRepository extends JpaRepository<Location, Integer> {
    
}
