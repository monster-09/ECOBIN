-- EcoBin E-Waste Management Database Schema

-- Create database
CREATE DATABASE IF NOT EXISTS ecobin_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ecobin_db;

-- Users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email)
);

-- E-Waste Requests table
CREATE TABLE ewaste_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    item_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    quantity INT,
    description TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    request_number VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_request_number (request_number),
    INDEX idx_created_at (created_at)
);

-- Insert sample data (optional)
-- INSERT INTO users (first_name, last_name, email, password, phone_number, address)
-- VALUES ('John', 'Doe', 'john@example.com', '$2a$10$...', '1234567890', '123 Main St');

-- INSERT INTO ewaste_requests (user_id, item_name, category, quantity, description, status)
-- VALUES (1, 'Laptop', 'Electronics', 1, 'Old laptop for recycling', 'PENDING');