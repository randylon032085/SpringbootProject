package com.dylan.sweeandbutter3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.sweeandbutter3.dto.sales.request.SalesCreateRequest;
import com.dylan.sweeandbutter3.dto.sales.response.SaleResponse;
import com.dylan.sweeandbutter3.model.Product;
import com.dylan.sweeandbutter3.model.Sales;
import com.dylan.sweeandbutter3.model.User;
import com.dylan.sweeandbutter3.repositories.ProductRespository;
import com.dylan.sweeandbutter3.repositories.SalesRepository;
import com.dylan.sweeandbutter3.repositories.UserRepository;
import com.dylan.sweeandbutter3.util.SaleMapper;

@Service
public class SaleService {

    @Autowired
    private SalesRepository saleRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ProductRespository productRepo;

    @Transactional(readOnly = true)
    public Page<SaleResponse> getAllSales(Pageable pageable) {
        return saleRepo.findAll(pageable).map(SaleMapper::toDto);
    }

    @Transactional
    public SaleResponse createSales(SalesCreateRequest salesCreateRequest) {

        System.out.println("IDS");
        System.out.println(salesCreateRequest.getProduct_id());
        System.out.println(salesCreateRequest.getEmployee_id());
        System.out.println(salesCreateRequest.getCustomer_id());

        Sales sales = SaleMapper.toEntity(salesCreateRequest);

        Product product = productRepo.findById(salesCreateRequest.getProduct_id())
                .orElseThrow(() -> new RuntimeException("Product not found id " + salesCreateRequest.getProduct_id()));
        sales.setProduct(product);

        User userEmployee = userRepo.findById(salesCreateRequest.getEmployee_id())
                .orElseThrow(() -> new RuntimeException("Employee not found id" + salesCreateRequest.getEmployee_id()));
        sales.setEmployeeuser(userEmployee);

        User userCustomer = userRepo.findById(salesCreateRequest.getCustomer_id())
                .orElseThrow(() -> new RuntimeException("Customer not found id" + salesCreateRequest.getCustomer_id()));
        sales.setCustomeruser(userCustomer);

        Sales saveSales = saleRepo.save(sales);

        return SaleMapper.toDto(saveSales);

    }

}
