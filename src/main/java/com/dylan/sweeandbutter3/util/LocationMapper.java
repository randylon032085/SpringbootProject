package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.location.request.LocationCreateRequest;
import com.dylan.sweeandbutter3.dto.location.response.LocationResponse;
import com.dylan.sweeandbutter3.model.Location;

public class LocationMapper {

    public static LocationResponse toDto(Location location) {
        if (location == null)
            return null;
        return new LocationResponse(
                location.getAddress(),
                location.getPostcode());
    }

    public static Location toEntity(LocationCreateRequest locationCreateRequest){
        if(locationCreateRequest == null) return null;
        Location location = new Location();
        location.setAddress(locationCreateRequest.getAddress());
        location.setPostcode(locationCreateRequest.getPostcode());
        System.out.println("BEFORE RETURN");

        System.out.println(location);
        return location;

    }

}
