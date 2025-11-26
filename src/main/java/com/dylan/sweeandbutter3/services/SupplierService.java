package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.supplier.request.SupplierCreateRequest;
import com.dylan.sweeandbutter3.dto.supplier.response.SupplierResponse;
import com.dylan.sweeandbutter3.model.Supplier;
import com.dylan.sweeandbutter3.repositories.SupplierRepository;
import com.dylan.sweeandbutter3.util.SupplierMapper;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepo;

    @Transactional
    public SupplierResponse createSupplier(SupplierCreateRequest supplierCreateRequest) {
        Supplier supplier = SupplierMapper.toEntity(supplierCreateRequest);
        Supplier saveSupplier = supplierRepo.save(supplier);

        return SupplierMapper.toDto(saveSupplier);
    }
}
