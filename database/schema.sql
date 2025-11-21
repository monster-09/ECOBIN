-- EcoBin Database Schema
-- E-Waste Management System Database

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS ecobin CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecobin;

-- Users table for authentication and profile management
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255), -- null for OAuth users
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    postal_code VARCHAR(20),
    profile_image_url VARCHAR(500),
    auth_provider ENUM('LOCAL', 'GOOGLE') DEFAULT 'LOCAL',
    oauth_id VARCHAR(255), -- Google user ID
    role ENUM('USER', 'ADMIN', 'PICKUP_PERSONNEL') DEFAULT 'USER',
    is_email_verified BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    total_requests_submitted INT DEFAULT 0,
    certificate_eligible BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login TIMESTAMP,

    INDEX idx_email (email),
    INDEX idx_oauth_id (oauth_id),
    INDEX idx_role (role),
    INDEX idx_created_at (created_at)
);

-- E-Waste Requests table
CREATE TABLE ewaste_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    request_number VARCHAR(50) UNIQUE NOT NULL, -- AUTO-generated: ECO-2024-0001
    category ENUM('SMARTPHONE', 'LAPTOP', 'DESKTOP', 'TV', 'MONITOR', 'PRINTER',
                  'TABLET', 'CAMERA', 'GAMING_CONSOLE', 'APPLIANCE', 'BATTERY',
                  'CABLE_CHARGER', 'OTHER') NOT NULL,
    custom_category_name VARCHAR(100), -- If category = OTHER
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
    pickup_time_preference VARCHAR(100), -- e.g., "Morning 9AM-12PM"
    contact_phone VARCHAR(20),
    special_instructions TEXT,
    status ENUM('SUBMITTED', 'UNDER_REVIEW', 'APPROVED', 'SCHEDULED', 'PICKED_UP',
                'PROCESSING', 'COMPLETED', 'CANCELLED', 'REJECTED') DEFAULT 'SUBMITTED',
    admin_notes TEXT,
    pickup_personnel_id BIGINT,
    scheduled_pickup_date DATETIME,
    completed_date DATETIME,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (pickup_personnel_id) REFERENCES users(id) ON DELETE SET NULL,

    INDEX idx_user_id (user_id),
    INDEX idx_request_number (request_number),
    INDEX idx_status (status),
    INDEX idx_category (category),
    INDEX idx_created_at (created_at),
    INDEX idx_pickup_date (scheduled_pickup_date)
);

-- Request Images table
CREATE TABLE request_images (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    request_id BIGINT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    image_type ENUM('FRONT', 'BACK', 'LEFT', 'RIGHT', 'TOP', 'BOTTOM', 'DETAIL', 'OTHER') NOT NULL,
    image_order INT DEFAULT 0,
    file_size_bytes INT,
    file_name VARCHAR(255),
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (request_id) REFERENCES ewaste_requests(id) ON DELETE CASCADE,

    INDEX idx_request_id (request_id),
    INDEX idx_image_type (image_type)
);

-- Pickups table for pickup management
CREATE TABLE pickups (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    request_id BIGINT NOT NULL UNIQUE,
    pickup_personnel_id BIGINT NOT NULL,
    pickup_status ENUM('ASSIGNED', 'EN_ROUTE', 'ARRIVED', 'COLLECTED', 'CANCELLED') DEFAULT 'ASSIGNED',
    scheduled_pickup_datetime DATETIME NOT NULL,
    actual_pickup_datetime DATETIME,
    pickup_latitude DECIMAL(10,8),
    pickup_longitude DECIMAL(11,8),
    pickup_address_confirmed BOOLEAN DEFAULT FALSE,
    pickup_notes TEXT,
    user_rating INT, -- 1-5 stars after pickup
    user_feedback TEXT,
    completion_photo_url VARCHAR(500),
    distance_km DECIMAL(8,2),
    estimated_duration_minutes INT,
    actual_duration_minutes INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (request_id) REFERENCES ewaste_requests(id) ON DELETE CASCADE,
    FOREIGN KEY (pickup_personnel_id) REFERENCES users(id) ON DELETE CASCADE,

    INDEX idx_request_id (request_id),
    INDEX idx_pickup_personnel_id (pickup_personnel_id),
    INDEX idx_pickup_status (pickup_status),
    INDEX idx_scheduled_date (scheduled_pickup_datetime)
);

-- Pickup Personnel Location tracking
CREATE TABLE pickup_personnel_location (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    personnel_id BIGINT NOT NULL,
    latitude DECIMAL(10,8) NOT NULL,
    longitude DECIMAL(11,8) NOT NULL,
    accuracy_meters DECIMAL(8,2),
    speed_kmh DECIMAL(6,2),
    heading_degrees INT,
    location_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE,

    FOREIGN KEY (personnel_id) REFERENCES users(id) ON DELETE CASCADE,

    INDEX idx_personnel_id (personnel_id),
    INDEX idx_location_timestamp (location_timestamp),
    INDEX idx_is_active (is_active)
);

-- Notifications table
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    request_id BIGINT,
    pickup_id BIGINT,
    notification_type ENUM('EMAIL', 'SMS', 'IN_APP', 'PUSH') NOT NULL,
    category ENUM('REQUEST_SUBMITTED', 'REQUEST_APPROVED', 'REQUEST_REJECTED', 'PICKUP_SCHEDULED',
                  'PICKUP_ASSIGNED', 'PICKUP_EN_ROUTE', 'PICKUP_ARRIVED', 'PICKUP_COMPLETED',
                  'REQUEST_COMPLETED', 'CERTIFICATE_GENERATED', 'USER_REGISTERED',
                  'PASSWORD_RESET', 'PROMOTIONAL', 'SYSTEM_ANNOUNCEMENT') NOT NULL,
    recipient VARCHAR(255) NOT NULL, -- email or phone number
    subject VARCHAR(255),
    message TEXT NOT NULL,
    template_name VARCHAR(100),
    template_variables JSON,
    status ENUM('PENDING', 'SENT', 'DELIVERED', 'FAILED', 'BOUNCED') DEFAULT 'PENDING',
    sent_at TIMESTAMP NULL,
    delivered_at TIMESTAMP NULL,
    failed_at TIMESTAMP NULL,
    failure_reason TEXT,
    external_id VARCHAR(255), -- SendGrid message ID, Twilio SID
    retry_count INT DEFAULT 0,
    scheduled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (request_id) REFERENCES ewaste_requests(id) ON DELETE CASCADE,
    FOREIGN KEY (pickup_id) REFERENCES pickups(id) ON DELETE CASCADE,

    INDEX idx_user_id (user_id),
    INDEX idx_notification_type (notification_type),
    INDEX idx_category (category),
    INDEX idx_status (status),
    INDEX idx_scheduled_at (scheduled_at)
);

-- User Notification Preferences
CREATE TABLE notification_preferences (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    notification_category ENUM('REQUEST_UPDATES', 'PICKUP_NOTIFICATIONS', 'MARKETING',
                              'NEWSLETTER', 'SYSTEM_UPDATES', 'CERTIFICATE_REMINDERS') NOT NULL,
    email_enabled BOOLEAN DEFAULT TRUE,
    sms_enabled BOOLEAN DEFAULT FALSE,
    in_app_enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_category (user_id, notification_category)
);

-- User Query Messages table
CREATE TABLE query_messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    subject VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    admin_reply TEXT,
    status ENUM('OPEN', 'REPLIED', 'CLOSED') DEFAULT 'OPEN',
    priority ENUM('LOW', 'MEDIUM', 'HIGH', 'URGENT') DEFAULT 'MEDIUM',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    replied_at TIMESTAMP NULL,
    replied_by BIGINT, -- Admin user ID
    closed_at TIMESTAMP NULL,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (replied_by) REFERENCES users(id) ON DELETE SET NULL,

    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_priority (priority),
    INDEX idx_created_at (created_at)
);

-- Certificates table for generating achievement certificates
CREATE TABLE certificates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    certificate_number VARCHAR(50) UNIQUE NOT NULL, -- Format: CERT-2024-0001
    certificate_type ENUM('ACHIEVEMENT', 'MILESTONE', 'ENVIRONMENTAL_IMPACT') DEFAULT 'ACHIEVEMENT',
    title VARCHAR(255) NOT NULL,
    description TEXT,
    total_requests INT NOT NULL,
    total_weight_kg DECIMAL(10,2),
    environmental_impact JSON, -- CO2 saved, trees equivalent, etc.
    certificate_url VARCHAR(500), -- PDF file URL
    issued_date DATE NOT NULL,
    is_downloadable BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,

    INDEX idx_user_id (user_id),
    INDEX idx_certificate_number (certificate_number),
    INDEX idx_issued_date (issued_date)
);

-- System Settings table for configuration
CREATE TABLE system_settings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    setting_key VARCHAR(100) UNIQUE NOT NULL,
    setting_value TEXT,
    setting_type ENUM('STRING', 'NUMBER', 'BOOLEAN', 'JSON') DEFAULT 'STRING',
    description TEXT,
    is_public BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_setting_key (setting_key)
);

-- Insert default system settings
INSERT INTO system_settings (setting_key, setting_value, setting_type, description, is_public) VALUES
('request_number_sequence', '1', 'NUMBER', 'Current sequence for request number generation', FALSE),
('certificate_number_sequence', '1', 'NUMBER', 'Current sequence for certificate number generation', FALSE),
('max_requests_per_day', '10', 'NUMBER', 'Maximum requests a user can submit per day', TRUE),
('pickup_cutoff_hours', '48', 'NUMBER', 'Minimum hours required before pickup', TRUE),
('certificate_eligible_requests', '10', 'NUMBER', 'Number of completed requests for certificate eligibility', TRUE),
('maintenance_mode', 'false', 'BOOLEAN', 'Enable maintenance mode', TRUE),
('app_version', '1.0.0', 'STRING', 'Current application version', TRUE);

-- Create a default admin user (password: admin123)
-- In production, this should be handled more securely
INSERT INTO users (email, password_hash, first_name, last_name, role, is_email_verified, is_active) VALUES
('admin@ecobin.com', '$2a$10$YJZa8vE6hWQrzBgdZo9lv.9G2QlQq7Z8FFNqfEeE2oWQlrTmBzCSe', 'Admin', 'User', 'ADMIN', TRUE, TRUE);

-- Create indexes for better performance
CREATE INDEX idx_users_email_active ON users(email, is_active);
CREATE INDEX idx_ewaste_requests_user_status ON ewaste_requests(user_id, status);
CREATE INDEX idx_ewaste_requests_status_date ON ewaste_requests(status, created_at);
CREATE INDEX idx_pickups_personnel_status ON pickups(pickup_personnel_id, pickup_status);
CREATE INDEX idx_notifications_user_status ON notifications(user_id, status);