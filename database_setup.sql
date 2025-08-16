-- ATM Management System Database Setup
-- Run this script in MySQL to create the database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS atm_db;
USE atm_db;

-- Create accounts table
CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    pin VARCHAR(10) NOT NULL,
    balance DECIMAL(10,2) DEFAULT 0.00,
    account_holder_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create transactions table
CREATE TABLE IF NOT EXISTS transactions (
    transaction_id VARCHAR(50) PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    description TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);

-- Insert sample accounts
INSERT INTO accounts (account_number, pin, balance, account_holder_name) VALUES
('1234567890', '1234', 5000.00, 'John Doe'),
('0987654321', '5678', 3000.00, 'Jane Smith'),
('1122334455', '9999', 7500.00, 'Bob Johnson');

-- Create indexes for better performance
CREATE INDEX idx_account_number ON accounts(account_number);
CREATE INDEX idx_transaction_account ON transactions(account_number);
CREATE INDEX idx_transaction_timestamp ON transactions(timestamp);

-- Show tables
SHOW TABLES;

-- Show sample data
SELECT * FROM accounts;
