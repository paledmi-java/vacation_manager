CREATE TABLE employee(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    department VARCHAR(20) NOT NULL,
    email VARCHAR (40) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE vacation_requests(
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    comment VARCHAR(50),
    employee_id BIGINT,
    FOREIGN KEY (employee_id) REFERENCES employee(id)
);