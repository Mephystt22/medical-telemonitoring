-- Medical Telemonitoring System - Database Schema
-- Run this file in MySQL/MariaDB to create all tables

CREATE DATABASE IF NOT EXISTS medical_db;
USE medical_db;

-- Patient table
CREATE TABLE IF NOT EXISTS patient (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    first_name  VARCHAR(50)  NOT NULL,
    last_name   VARCHAR(50)  NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    phone       VARCHAR(20),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Doctor table
CREATE TABLE IF NOT EXISTS doctor (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50)  NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    specialization  VARCHAR(100),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Measurement table (vital signs)
CREATE TABLE IF NOT EXISTS measurement (
    id                  INT PRIMARY KEY AUTO_INCREMENT,
    patient_id          INT NOT NULL,
    temperature         DOUBLE,
    heart_rate          INT,
    blood_pressure      VARCHAR(10),
    blood_glucose       DOUBLE,
    oxygen_saturation   DOUBLE,
    measured_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes               TEXT,
    FOREIGN KEY (patient_id) REFERENCES patient(id) ON DELETE CASCADE
);

-- Alert table
CREATE TABLE IF NOT EXISTS alert (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    patient_id      INT NOT NULL,
    measurement_id  INT,
    alert_type      VARCHAR(50)  NOT NULL,
    severity        VARCHAR(20)  NOT NULL,
    message         VARCHAR(500),
    status          VARCHAR(20)  DEFAULT 'NEW',
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id)     REFERENCES patient(id)     ON DELETE CASCADE,
    FOREIGN KEY (measurement_id) REFERENCES measurement(id) ON DELETE SET NULL
);

-- Test data
INSERT INTO patient (first_name, last_name, email, phone)
VALUES ('Ahmed',  'Benali', 'ahmed@test.com',  '0612345678'),
       ('Fatima', 'Zahra',  'fatima@test.com', '0687654321');

INSERT INTO doctor (first_name, last_name, email, specialization)
VALUES ('Karim', 'Idrissi', 'karim@hospital.com', 'Cardiologie');
