package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.department.request.DepartmentCreateRequest;
import com.dylan.sweeandbutter3.dto.department.response.DepartmentResponse;
import com.dylan.sweeandbutter3.model.Department;
import com.dylan.sweeandbutter3.repositories.DepartmentRepository;
import com.dylan.sweeandbutter3.util.DepartmentMapper;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepo;


    //create department
    @Transactional
    public DepartmentResponse createDepartment(DepartmentCreateRequest departmentCreateRequest){
        Department department = DepartmentMapper.toEntity(departmentCreateRequest);
        Department saveDepartment = departmentRepo.save(department);
        return DepartmentMapper.toDto(saveDepartment);
    }
}
