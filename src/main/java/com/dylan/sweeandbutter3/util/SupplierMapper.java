package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.supplier.request.SupplierCreateRequest;
import com.dylan.sweeandbutter3.dto.supplier.response.SupplierResponse;
import com.dylan.sweeandbutter3.model.Supplier;

public class SupplierMapper {

    public static SupplierResponse toDto(Supplier supplier) {
        if (supplier == null)
            return null;
        return new SupplierResponse(
                supplier.getSuppliername());
    }

    public static Supplier toEntity(SupplierCreateRequest supplierCreateRequest){
        if(supplierCreateRequest == null) return null;

        Supplier supplier = new Supplier();

        supplier.setSuppliername(supplierCreateRequest.getSuppliername());

        return supplier;
    }


}
