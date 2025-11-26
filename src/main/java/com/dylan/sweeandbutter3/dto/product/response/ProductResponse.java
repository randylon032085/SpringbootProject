package com.dylan.sweeandbutter3.dto.product.response;

import java.time.LocalDateTime;

import com.dylan.sweeandbutter3.dto.supplier.response.SupplierResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {

    private String productname;
    private int productstock;

    private double price;

    private SupplierResponse supplier;

}
