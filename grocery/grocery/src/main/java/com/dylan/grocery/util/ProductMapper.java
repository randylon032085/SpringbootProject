package com.dylan.grocery.util;

import com.dylan.grocery.dto.product.response.ProductResponse;
import com.dylan.grocery.model.Product;

public class ProductMapper {

    public static ProductResponse toDto(Product product){
        if(product == null) return null;
        return new ProductResponse(
          product.getName(),
          product.getDescription(),
          product.getPrice(),
          product.getUnit(),
          product.getCreatedat(),
          product.getUpdatedat()
        );
    }
    
}
