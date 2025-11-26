package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.product.request.ProductCreateRequest;
import com.dylan.sweeandbutter3.dto.product.response.ProductResponse;
import com.dylan.sweeandbutter3.model.Product;
import com.dylan.sweeandbutter3.model.Supplier;
import com.dylan.sweeandbutter3.repositories.ProductRespository;
import com.dylan.sweeandbutter3.repositories.SupplierRepository;
import com.dylan.sweeandbutter3.util.ProductMapper;

@Service
public class ProductService {
    
    @Autowired 
    private ProductRespository productRepo;

    @Autowired
    private SupplierRepository supplierRepo;

    @Transactional
    public ProductResponse createProduct(ProductCreateRequest productCreateRequest){

        Product createprod = ProductMapper.toEntity(productCreateRequest);

        Supplier supplier = supplierRepo.findById(productCreateRequest.getSupplier_id())
        .orElseThrow(()-> new RuntimeException("Supplier not found id " + productCreateRequest.getSupplier_id()));
        createprod.setSupplier(supplier);

        Product saveProduct = productRepo.save(createprod);
        return ProductMapper.toDto(saveProduct);
    }
}
