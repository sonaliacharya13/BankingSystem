CREATE DATABASE bankingSystem;
USE bankingSystem;
CREATE TABLE accounts(
	account_number INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    pin INT NOT NULL,
    balance DOUBLE DEFAULT 0
);
CREATE TABLE transactions(
	id INT AUTO_INCREMENT PRIMARY KEY,
    account_number INT,
    type VARCHAR(20),
    amount DOUBLE,
    date_time DATETIME,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
SHOW TABLES;
SELECT * FROM accounts;