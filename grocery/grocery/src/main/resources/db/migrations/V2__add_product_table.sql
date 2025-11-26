CREATE TABLE product(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    category_id BIGINT NOT NULL,
    sku varchar (50) UNIQUE,
    name varchar (50),
    price DECIMAL(10,2) NOT NULL,
    unit varchar(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(category_id) REFERENCES category (id)

)