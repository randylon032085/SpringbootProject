package com.dylan.sweeandbutter3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    
}
