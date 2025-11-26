package com.dylan.sweeandbutter3.dto.sales.response;

import java.time.LocalDateTime;

import com.dylan.sweeandbutter3.dto.product.response.ProductResponse;
import com.dylan.sweeandbutter3.dto.users.response.UsersResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleResponse {

    private int qty;
    private LocalDateTime saledate;

    private ProductResponse product;
    private UsersResponse useremployee;
    private UsersResponse usercustomer;

}
