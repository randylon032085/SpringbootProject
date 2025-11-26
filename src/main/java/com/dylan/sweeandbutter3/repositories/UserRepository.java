package com.dylan.sweeandbutter3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.User;

public interface  UserRepository extends JpaRepository<User, Integer> {
    
}
