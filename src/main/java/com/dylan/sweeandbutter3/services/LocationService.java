package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.location.request.LocationCreateRequest;
import com.dylan.sweeandbutter3.dto.location.response.LocationResponse;
import com.dylan.sweeandbutter3.model.Location;
import com.dylan.sweeandbutter3.repositories.LocationRepository;
import com.dylan.sweeandbutter3.util.LocationMapper;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepo;

    @Transactional
    public LocationResponse createLocation(LocationCreateRequest locationCreateRequest){
        Location location = LocationMapper.toEntity(locationCreateRequest);
        Location saveLocation = locationRepo.save(location);
        return LocationMapper.toDto(saveLocation);
    }

    
}
