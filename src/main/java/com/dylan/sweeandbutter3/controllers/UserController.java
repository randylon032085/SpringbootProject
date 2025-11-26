package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.users.request.UserCreateRequest;
import com.dylan.sweeandbutter3.dto.users.response.UsersResponse;
import com.dylan.sweeandbutter3.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<Page<UsersResponse>> getAllUser(Pageable pageable) {
        return ResponseEntity.ok(userService.getAllUser(pageable));
    }

    @PostMapping
    public ResponseEntity<UsersResponse> createUser(@Valid @RequestBody UserCreateRequest userCreateRequest){
        UsersResponse createUser = userService.createUser(userCreateRequest);
        return ResponseEntity.ok(createUser);
    }

}
