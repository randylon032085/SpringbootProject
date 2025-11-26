package com.dylan.sweeandbutter3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.sweeandbutter3.dto.location.request.LocationCreateRequest;
import com.dylan.sweeandbutter3.dto.location.response.LocationResponse;
import com.dylan.sweeandbutter3.services.LocationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationService locationServ;

    @PostMapping
    public ResponseEntity<LocationResponse> createLocation(@Valid @RequestBody LocationCreateRequest locationCreateRequest){
        LocationResponse createLoc = locationServ.createLocation(locationCreateRequest);
        return ResponseEntity.ok(createLoc);

    }
    
}
