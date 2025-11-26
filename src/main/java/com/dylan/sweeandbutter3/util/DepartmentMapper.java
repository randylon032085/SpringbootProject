package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.department.request.DepartmentCreateRequest;
import com.dylan.sweeandbutter3.dto.department.response.DepartmentResponse;
import com.dylan.sweeandbutter3.model.Department;

public class DepartmentMapper {

    public static DepartmentResponse toDto(Department department) {
        if (department == null)
            return null;
        return new DepartmentResponse(
                department.getName());
    }

    public static Department toEntity(DepartmentCreateRequest departmentCreateRequest){
        if(departmentCreateRequest == null) return null;
        Department department = new Department();

        department.setName(departmentCreateRequest.getName());
        return department;
    }

}
