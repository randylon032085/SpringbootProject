package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.users.request.UserCreateRequest;
import com.dylan.sweeandbutter3.dto.users.response.UsersResponse;
import com.dylan.sweeandbutter3.model.Department;
import com.dylan.sweeandbutter3.model.Location;
import com.dylan.sweeandbutter3.model.Role;
import com.dylan.sweeandbutter3.model.User;
import com.dylan.sweeandbutter3.repositories.DepartmentRepository;
import com.dylan.sweeandbutter3.repositories.LocationRepository;
import com.dylan.sweeandbutter3.repositories.RoleRepository;
import com.dylan.sweeandbutter3.repositories.UserRepository;
import com.dylan.sweeandbutter3.util.UserMapper;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;
    @Autowired
    private DepartmentRepository departmentRepo;
    @Autowired
    private LocationRepository locationRepo;
    @Autowired
    private RoleRepository roleRepo;


    @Transactional(readOnly = true)
    public Page<UsersResponse> getAllUser(Pageable pageable) {
        return userRepo.findAll(pageable).map(UserMapper::toDto);
    }

    @Transactional
    public UsersResponse createUser(UserCreateRequest userCreateRequest){

        User user  =  UserMapper.toEntity(userCreateRequest);

        Location location = locationRepo.findById(userCreateRequest.getLocation_id())
        .orElseThrow(()-> new RuntimeException("Location not found id" + userCreateRequest.getLocation_id()));
        user.setLocation(location);


        Department department = departmentRepo.findById(userCreateRequest.getDepartment_id())
        .orElseThrow(()-> new RuntimeException("Department not found id" + userCreateRequest.getDepartment_id()));
        user.setDepartment(department);

        Role role = roleRepo.findById(userCreateRequest.getRole_id())
        .orElseThrow(()-> new RuntimeException("Role not found id" + userCreateRequest.getRole_id()));
        user.setRole(role);

        User saveUser = userRepo.save(user);

        return UserMapper.toDto(saveUser);        

    }
}
