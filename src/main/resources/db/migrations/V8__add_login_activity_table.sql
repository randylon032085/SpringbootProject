DROP TABLE IF EXISTS loginactivity;
CREATE TABLE loginactivity(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT,
    login_time TIMESTAMP,
    logout_time TIMESTAMP,
    FOREIGN KEY(employee_id) REFERENCES user(id)
)