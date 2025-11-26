package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.department.request.DepartmentCreateRequest;
import com.dylan.sweeandbutter3.dto.department.response.DepartmentResponse;
import com.dylan.sweeandbutter3.services.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponse> createDeparment(@Valid @RequestBody DepartmentCreateRequest departmentCreateRequest){
        DepartmentResponse createdDept = departmentService.createDepartment(departmentCreateRequest);
        return ResponseEntity.ok(createdDept);
    }

    
    
}
