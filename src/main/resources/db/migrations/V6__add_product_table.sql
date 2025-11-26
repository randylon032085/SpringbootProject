DROP TABLE IF EXISTS product;
CREATE TABLE product(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    product_name varchar (100),
    product_stock BIGINT,
    date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    supplier_id BIGINT,
    price DECIMAL(10,2),
    FOREIGN KEY(supplier_id) REFERENCES supplier(id)
)



