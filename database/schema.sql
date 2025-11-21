-- EcoBin Database Schema
-- E-Waste Management System Database

CREATE DATABASE IF NOT EXISTS ecobin CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecobin;

-- Users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255),
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    postal_code VARCHAR(20),
    role ENUM('USER', 'ADMIN', 'PICKUP_PERSONNEL') DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email)
);

-- E-waste requests table
CREATE TABLE ewaste_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    request_number VARCHAR(50) UNIQUE NOT NULL,
    category ENUM('SMARTPHONE', 'LAPTOP', 'DESKTOP', 'TV', 'MONITOR', 'PRINTER',
                  'TABLET', 'CAMERA', 'GAMING_CONSOLE', 'APPLIANCE', 'BATTERY',
                  'CABLE_CHARGER', 'OTHER') NOT NULL,
    custom_category_name VARCHAR(100),
    brand VARCHAR(100),
    model VARCHAR(100),
    year_manufactured INT,
    condition ENUM('EXCELLENT', 'GOOD', 'FAIR', 'POOR', 'BROKEN') NOT NULL,
    working_status ENUM('FULLY_WORKING', 'PARTIALLY_WORKING', 'NOT_WORKING') NOT NULL,
    description TEXT,
    estimated_weight_kg DECIMAL(10,2),
    quantity INT DEFAULT 1,
    pickup_preference ENUM('HOME_PICKUP', 'DROP_OFF') NOT NULL,
    pickup_address TEXT,
    pickup_city VARCHAR(100),
    pickup_state VARCHAR(100),
    pickup_postal_code VARCHAR(20),
    pickup_date_requested DATE,
    pickup_time_preference VARCHAR(100),
    contact_phone VARCHAR(20),
    special_instructions TEXT,
    status ENUM('SUBMITTED', 'UNDER_REVIEW', 'APPROVED', 'SCHEDULED', 'PICKED_UP',
                'PROCESSING', 'COMPLETED', 'CANCELLED', 'REJECTED') DEFAULT 'SUBMITTED',
    admin_notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    completed_date TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
);

-- Insert a default admin user (password: admin123)
INSERT INTO users (email, password_hash, first_name, last_name, role) VALUES
('admin@ecobin.com', '$2a$10$rEaUh4gzbJnZQOEkXPiJO.E5jz.T1w0vNJ7YjNmE.Mj6Gv.jL3FQ', 'Admin', 'User', 'ADMIN');