package com.dylan.grocery.dto.product.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {


    private String name;
    private String description;
    private double price;
    private String unit;
    private LocalDateTime createdat;
    private LocalDateTime datedat;

}
