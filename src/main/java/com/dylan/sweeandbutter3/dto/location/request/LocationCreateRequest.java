package com.dylan.sweeandbutter3.dto.location.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LocationCreateRequest {

    @NotBlank
    private String address;
    @NotBlank
    private String postcode;

    
}
