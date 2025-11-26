package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.role.request.RoleCreateRequest;
import com.dylan.sweeandbutter3.dto.role.response.RoleResponse;
import com.dylan.sweeandbutter3.services.RoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleServ;

    @PostMapping
    public ResponseEntity<RoleResponse> createResponse(@Valid @RequestBody RoleCreateRequest roleCreateRequest){
        RoleResponse createRole = roleServ.createRole(roleCreateRequest);
        return ResponseEntity.ok(createRole);

    }
    
}
