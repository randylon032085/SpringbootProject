package com.dylan.sweeandbutter3.util;

import com.dylan.sweeandbutter3.dto.sales.request.SalesCreateRequest;
import com.dylan.sweeandbutter3.dto.sales.response.SaleResponse;
import com.dylan.sweeandbutter3.model.Sales;

public class SaleMapper {

    public static SaleResponse toDto(Sales sales) {

        if (sales == null)
            return null;

        return new SaleResponse(
                sales.getQty(),
                sales.getSaledate(),
                ProductMapper.toDto(sales.getProduct()),
                UserMapper.toDto(sales.getEmployeeuser()),
                UserMapper.toDto(sales.getCustomeruser())

        );

    }

    public static Sales toEntity(SalesCreateRequest salesCreateRequest) {
        if (salesCreateRequest == null)
            return null;
        Sales sales = new Sales();

        sales.setQty(salesCreateRequest.getQty());
        return sales;

    }

}
