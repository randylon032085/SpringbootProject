package com.dylan.sweeandbutter3.dto.users.response;

import com.dylan.sweeandbutter3.dto.department.response.DepartmentResponse;
import com.dylan.sweeandbutter3.dto.location.response.LocationResponse;
import com.dylan.sweeandbutter3.dto.role.response.RoleResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersResponse {

    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private int contactnumber;

    private LocationResponse location;
    private RoleResponse role;
    private DepartmentResponse department;

}
