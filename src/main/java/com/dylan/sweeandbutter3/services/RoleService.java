package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dylan.sweeandbutter3.dto.role.request.RoleCreateRequest;
import com.dylan.sweeandbutter3.dto.role.response.RoleResponse;
import com.dylan.sweeandbutter3.model.Role;
import com.dylan.sweeandbutter3.repositories.RoleRepository;
import com.dylan.sweeandbutter3.util.RoleMapper;

import jakarta.transaction.Transactional;

@Service
public class RoleService {
    
    @Autowired
    private RoleRepository roleRepo;

    @Transactional
    public RoleResponse createRole(RoleCreateRequest roleCreateRequest){
        Role role = RoleMapper.toEntity(roleCreateRequest);
        Role saveRole = roleRepo.save(role);
        return RoleMapper.toDto(saveRole);
    }
    

}

