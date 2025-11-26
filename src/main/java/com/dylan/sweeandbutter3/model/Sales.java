package com.dylan.sweeandbutter3.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sales")
public class Sales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "qty")
    private int qty;

    @Column(name = "sale_date")
    private LocalDateTime saledate;

    @ManyToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "id")
    private User employeeuser;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private User customeruser;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Product product;

}
