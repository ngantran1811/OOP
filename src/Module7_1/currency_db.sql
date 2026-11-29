DROP DATABASE IF EXISTS currency_db;
CREATE DATABASE currency_db;
USE currency_db;

CREATE TABLE CURRENCY (
    abbreviation VARCHAR(3) NOT NULL,  
    name VARCHAR(50) NOT NULL,
    rate DECIMAL(12,6) NOT NULL,
    PRIMARY KEY (abbreviation)
);

INSERT INTO CURRENCY (abbreviation, name, rate) VALUES
    ('USD', 'US Dollar', 1.000000),
    ('EUR', 'Euro', 1.050000),
    ('GBP', 'British Pound', 1.260000),
    ('JPY', 'Japanese Yen', 0.006500);

DROP USER IF EXISTS 'appuser'@'localhost';
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'password';
GRANT SELECT ON currency_db.* TO 'appuser'@'localhost';
