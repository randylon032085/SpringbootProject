DROP TABLE IF EXISTS location;
CREATE TABLE location(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    address varchar (100),
    post_code varchar (100)
)