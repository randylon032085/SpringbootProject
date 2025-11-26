package com.dylan.sweeandbutter3.dto.product.request;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreateRequest {

    @NotBlank
    private String productname;

    @NonNull
    private int productstock;

    @NotNull
    private double price;

    @NotNull
    private int supplier_id;



    
}
