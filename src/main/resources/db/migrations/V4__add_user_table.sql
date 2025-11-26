DROP TABLE IF EXISTS user;
CREATE TABLE user(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    role_id BIGINT NOT NULL,
    loc_id BIGINT NOT NULL,
    dept_id BIGINT NOT NULL,
    first_name varchar (100),
    last_name varchar (100),
    email varchar (100),
    contact_number int,
    password varchar (100),
    FOREIGN KEY(role_id) REFERENCES role(id),
    FOREIGN KEY(dept_id) REFERENCES department(id),
    FOREIGN KEY(loc_id) REFERENCES location(id)
    
)