package com.dylan.sweeandbutter3.dto.supplier.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierCreateRequest {

    @NotBlank
    private String suppliername;

    
}
