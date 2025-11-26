DROP TABLE IF EXISTS sales;
CREATE TABLE sales(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT,
    customer_id BIGINT,
    qty BIGINT,
    employee_id BIGINT,
    sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(product_id) REFERENCES product(id),
    FOREIGN KEY(customer_id) REFERENCES user(id),
    FOREIGN KEY (employee_id) REFERENCES user(id)

)