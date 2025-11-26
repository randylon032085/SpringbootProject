package com.dylan.sweeandbutter3.dto.sales.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesCreateRequest {

    @NotNull
    private int qty;

    @NotNull
    private int product_id;

    @NotNull
    private int employee_id;

    @NotNull
    private int customer_id;

}
