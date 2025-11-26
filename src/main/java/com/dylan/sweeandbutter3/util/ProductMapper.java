package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.product.request.ProductCreateRequest;
import com.dylan.sweeandbutter3.dto.product.response.ProductResponse;
import com.dylan.sweeandbutter3.model.Product;

public class ProductMapper {

    public static ProductResponse toDto(Product product) {
        if (product == null)
            return null;
        return new ProductResponse(
                product.getProductname(),
                product.getProductstock(),

                product.getPrice(),

                SupplierMapper.toDto(product.getSupplier()));

    }

    public static Product toEntity(ProductCreateRequest productCreateRequest) {
        if (productCreateRequest == null)
            return null;

        Product product = new Product();

        product.setProductname(productCreateRequest.getProductname());
        product.setProductstock(productCreateRequest.getProductstock());
        product.setPrice(productCreateRequest.getPrice());
        return product;
    }

}
