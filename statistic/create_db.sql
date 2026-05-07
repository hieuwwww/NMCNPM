-- SQL script to create database and tables for the statistic app
-- Adjust the user/password and run as a user with CREATE DATABASE privileges

CREATE DATABASE IF NOT EXISTS statisticdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE statisticdb;


/* Note: food_stat is a DTO in the application layer,
   not a physical table in the database. */


-- (Optional) Add tables for invoices/order items if you want to compute stats from raw data
-- CREATE TABLE invoice (...);
-- CREATE TABLE invoice_item (...);

-- Dish table (individual menu items)
CREATE TABLE IF NOT EXISTS dish (
  dish_id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  category VARCHAR(100),
  price INT NOT NULL
);

-- Combo table
CREATE TABLE IF NOT EXISTS combo (
  combo_id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  combo_price INT NOT NULL
);

-- Combo detail: which dishes are in a combo
CREATE TABLE IF NOT EXISTS combo_detail (
  id INT AUTO_INCREMENT PRIMARY KEY,
  combo_id VARCHAR(32) NOT NULL,
  dish_id VARCHAR(32) NOT NULL,
  quantity INT NOT NULL DEFAULT 1,
  FOREIGN KEY (combo_id) REFERENCES combo(combo_id),
  FOREIGN KEY (dish_id) REFERENCES dish(dish_id)
);

-- Bill (invoice)
CREATE TABLE IF NOT EXISTS bill (
  bill_id VARCHAR(64) PRIMARY KEY,
  table_no INT,
  employee_id VARCHAR(32),
  customer_id VARCHAR(32),
  created_date DATETIME,
  total_amount BIGINT
);

-- Bill dish details (individual dishes sold)
CREATE TABLE IF NOT EXISTS bill_dish_detail (
  id INT AUTO_INCREMENT PRIMARY KEY,
  bill_id VARCHAR(64) NOT NULL,
  dish_id VARCHAR(32) NOT NULL,
  quantity INT NOT NULL,
  unit_price INT NOT NULL,
  line_amount BIGINT NOT NULL,
  callDateTime DATETIME,
  FOREIGN KEY (bill_id) REFERENCES bill(bill_id),
  FOREIGN KEY (dish_id) REFERENCES dish(dish_id)
);

-- Bill combo details (combo sales)
CREATE TABLE IF NOT EXISTS bill_combo_detail (
  id INT AUTO_INCREMENT PRIMARY KEY,
  bill_id VARCHAR(64) NOT NULL,
  combo_id VARCHAR(32) NOT NULL,
  quantity INT NOT NULL,
  unit_price INT NOT NULL,
  line_amount BIGINT NOT NULL,
  callDateTime DATETIME,
  FOREIGN KEY (bill_id) REFERENCES bill(bill_id),
  FOREIGN KEY (combo_id) REFERENCES combo(combo_id)
);

-- Users / employees / customers
CREATE TABLE IF NOT EXISTS user_account (
  user_id VARCHAR(32) PRIMARY KEY,
  username VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  fullname VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS employee (
  employee_id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(255),
  position VARCHAR(100),
  salary INT
);

CREATE TABLE IF NOT EXISTS customer (
  customer_id VARCHAR(32) PRIMARY KEY,
  name VARCHAR(255),
  phone VARCHAR(50),
  email VARCHAR(255),
  address VARCHAR(500)
);

INSERT INTO employee (employee_id, name, position, salary) VALUES
('E001', 'Nguyen Van A', 'Thu ngan', 8500000),
('E002', 'Tran Thi B', 'Phuc vu', 8000000),
('E003', 'Le Van C', 'Quan ly', 12000000)
ON DUPLICATE KEY UPDATE name=VALUES(name), position=VALUES(position), salary=VALUES(salary);

INSERT INTO customer (customer_id, name, phone, email, address) VALUES
('C001', 'Pham Minh An', '0901000001', 'an.pm@example.com', 'Ha Noi'),
('C002', 'Do Thanh Binh', '0901000002', 'binh.dt@example.com', 'Hai Phong'),
('C003', 'Vu Ngoc Chi', '0901000003', 'chi.vn@example.com', 'Da Nang')
ON DUPLICATE KEY UPDATE name=VALUES(name), phone=VALUES(phone), email=VALUES(email), address=VALUES(address);

-- Sample dishes and combos
INSERT INTO dish (dish_id, name, category, price) VALUES
("MN001", "Phở bò", "Chính", 75000),
("MN015", "Bún chả", "Chính", 60000)
ON DUPLICATE KEY UPDATE name=VALUES(name), category=VALUES(category), price=VALUES(price);

INSERT INTO combo (combo_id, name, description, combo_price) VALUES
("CB002", "Combo gia đình 4 người", "Combo tiết kiệm", 200000)
ON DUPLICATE KEY UPDATE name=VALUES(name), description=VALUES(description), combo_price=VALUES(combo_price);

-- Sample combo details (e.g., combo includes MN001 x2 + MN015 x2)
INSERT INTO combo_detail (combo_id, dish_id, quantity) VALUES
("CB002", "MN001", 2),
("CB002", "MN015", 2)
ON DUPLICATE KEY UPDATE quantity=VALUES(quantity);

-- Diverse sample data: 20 invoices, each with 2 dishes and 1 combo
INSERT INTO bill (bill_id, table_no, employee_id, customer_id, created_date, total_amount) VALUES
('HD-20260401-001', 1, 'E001', 'C001', '2026-04-01 11:15:00', 410000),
('HD-20260402-002', 2, 'E002', 'C002', '2026-04-02 12:20:00', 395000),
('HD-20260403-003', 3, 'E003', 'C003', '2026-04-03 18:05:00', 485000),
('HD-20260404-004', 4, 'E001', 'C002', '2026-04-04 19:10:00', 335000),
('HD-20260405-005', 5, 'E002', 'C001', '2026-04-05 11:45:00', 470000),
('HD-20260406-006', 1, 'E003', 'C003', '2026-04-06 13:30:00', 455000),
('HD-20260407-007', 2, 'E001', 'C001', '2026-04-07 18:25:00', 410000),
('HD-20260408-008', 3, 'E002', 'C002', '2026-04-08 12:40:00', 395000),
('HD-20260409-009', 4, 'E003', 'C003', '2026-04-09 20:15:00', 410000),
('HD-20260410-010', 5, 'E001', 'C002', '2026-04-10 11:05:00', 485000),
('HD-20260411-011', 1, 'E002', 'C001', '2026-04-11 12:50:00', 395000),
('HD-20260412-012', 2, 'E003', 'C003', '2026-04-12 18:35:00', 470000),
('HD-20260413-013', 3, 'E001', 'C001', '2026-04-13 19:45:00', 335000),
('HD-20260414-014', 4, 'E002', 'C002', '2026-04-14 11:25:00', 470000),
('HD-20260415-015', 5, 'E003', 'C003', '2026-04-15 13:10:00', 485000),
('HD-20260416-016', 1, 'E001', 'C002', '2026-04-16 18:55:00', 395000),
('HD-20260417-017', 2, 'E002', 'C001', '2026-04-17 12:15:00', 530000),
('HD-20260418-018', 3, 'E003', 'C003', '2026-04-18 19:20:00', 335000),
('HD-20260419-019', 4, 'E001', 'C002', '2026-04-19 11:35:00', 470000),
('HD-20260420-020', 5, 'E002', 'C001', '2026-04-20 19:15:00', 485000)
ON DUPLICATE KEY UPDATE table_no=VALUES(table_no), employee_id=VALUES(employee_id), customer_id=VALUES(customer_id), created_date=VALUES(created_date), total_amount=VALUES(total_amount);

INSERT INTO bill_dish_detail (bill_id, dish_id, quantity, unit_price, line_amount, callDateTime) VALUES
('HD-20260401-001', 'MN001', 2, 75000, 150000, '2026-04-01 11:15:00'),
('HD-20260401-001', 'MN015', 1, 60000, 60000, '2026-04-01 11:15:00'),
('HD-20260402-002', 'MN001', 1, 75000, 75000, '2026-04-02 12:20:00'),
('HD-20260402-002', 'MN015', 2, 60000, 120000, '2026-04-02 12:20:00'),
('HD-20260403-003', 'MN001', 3, 75000, 225000, '2026-04-03 18:05:00'),
('HD-20260403-003', 'MN015', 1, 60000, 60000, '2026-04-03 18:05:00'),
('HD-20260404-004', 'MN001', 1, 75000, 75000, '2026-04-04 19:10:00'),
('HD-20260404-004', 'MN015', 1, 60000, 60000, '2026-04-04 19:10:00'),
('HD-20260405-005', 'MN001', 2, 75000, 150000, '2026-04-05 11:45:00'),
('HD-20260405-005', 'MN015', 2, 60000, 120000, '2026-04-05 11:45:00'),
('HD-20260406-006', 'MN001', 1, 75000, 75000, '2026-04-06 13:30:00'),
('HD-20260406-006', 'MN015', 3, 60000, 180000, '2026-04-06 13:30:00'),
('HD-20260407-007', 'MN001', 2, 75000, 150000, '2026-04-07 18:25:00'),
('HD-20260407-007', 'MN015', 1, 60000, 60000, '2026-04-07 18:25:00'),
('HD-20260408-008', 'MN001', 1, 75000, 75000, '2026-04-08 12:40:00'),
('HD-20260408-008', 'MN015', 2, 60000, 120000, '2026-04-08 12:40:00'),
('HD-20260409-009', 'MN001', 2, 75000, 150000, '2026-04-09 20:15:00'),
('HD-20260409-009', 'MN015', 1, 60000, 60000, '2026-04-09 20:15:00'),
('HD-20260410-010', 'MN001', 3, 75000, 225000, '2026-04-10 11:05:00'),
('HD-20260410-010', 'MN015', 1, 60000, 60000, '2026-04-10 11:05:00'),
('HD-20260411-011', 'MN001', 1, 75000, 75000, '2026-04-11 12:50:00'),
('HD-20260411-011', 'MN015', 2, 60000, 120000, '2026-04-11 12:50:00'),
('HD-20260412-012', 'MN001', 2, 75000, 150000, '2026-04-12 18:35:00'),
('HD-20260412-012', 'MN015', 2, 60000, 120000, '2026-04-12 18:35:00'),
('HD-20260413-013', 'MN001', 1, 75000, 75000, '2026-04-13 19:45:00'),
('HD-20260413-013', 'MN015', 1, 60000, 60000, '2026-04-13 19:45:00'),
('HD-20260414-014', 'MN001', 2, 75000, 150000, '2026-04-14 11:25:00'),
('HD-20260414-014', 'MN015', 2, 60000, 120000, '2026-04-14 11:25:00'),
('HD-20260415-015', 'MN001', 3, 75000, 225000, '2026-04-15 13:10:00'),
('HD-20260415-015', 'MN015', 1, 60000, 60000, '2026-04-15 13:10:00'),
('HD-20260416-016', 'MN001', 1, 75000, 75000, '2026-04-16 18:55:00'),
('HD-20260416-016', 'MN015', 2, 60000, 120000, '2026-04-16 18:55:00'),
('HD-20260417-017', 'MN001', 2, 75000, 150000, '2026-04-17 12:15:00'),
('HD-20260417-017', 'MN015', 3, 60000, 180000, '2026-04-17 12:15:00'),
('HD-20260418-018', 'MN001', 1, 75000, 75000, '2026-04-18 19:20:00'),
('HD-20260418-018', 'MN015', 1, 60000, 60000, '2026-04-18 19:20:00'),
('HD-20260419-019', 'MN001', 2, 75000, 150000, '2026-04-19 11:35:00'),
('HD-20260419-019', 'MN015', 2, 60000, 120000, '2026-04-19 11:35:00'),
('HD-20260420-020', 'MN001', 3, 75000, 225000, '2026-04-20 19:15:00'),
('HD-20260420-020', 'MN015', 1, 60000, 60000, '2026-04-20 19:15:00')
ON DUPLICATE KEY UPDATE quantity=VALUES(quantity), unit_price=VALUES(unit_price), line_amount=VALUES(line_amount), callDateTime=VALUES(callDateTime);

INSERT INTO bill_combo_detail (bill_id, combo_id, quantity, unit_price, line_amount, callDateTime) VALUES
('HD-20260401-001', 'CB002', 1, 200000, 200000, '2026-04-01 11:15:00'),
('HD-20260402-002', 'CB002', 1, 200000, 200000, '2026-04-02 12:20:00'),
('HD-20260403-003', 'CB002', 1, 200000, 200000, '2026-04-03 18:05:00'),
('HD-20260404-004', 'CB002', 1, 200000, 200000, '2026-04-04 19:10:00'),
('HD-20260405-005', 'CB002', 1, 200000, 200000, '2026-04-05 11:45:00'),
('HD-20260406-006', 'CB002', 1, 200000, 200000, '2026-04-06 13:30:00'),
('HD-20260407-007', 'CB002', 1, 200000, 200000, '2026-04-07 18:25:00'),
('HD-20260408-008', 'CB002', 1, 200000, 200000, '2026-04-08 12:40:00'),
('HD-20260409-009', 'CB002', 1, 200000, 200000, '2026-04-09 20:15:00'),
('HD-20260410-010', 'CB002', 1, 200000, 200000, '2026-04-10 11:05:00'),
('HD-20260411-011', 'CB002', 1, 200000, 200000, '2026-04-11 12:50:00'),
('HD-20260412-012', 'CB002', 1, 200000, 200000, '2026-04-12 18:35:00'),
('HD-20260413-013', 'CB002', 1, 200000, 200000, '2026-04-13 19:45:00'),
('HD-20260414-014', 'CB002', 1, 200000, 200000, '2026-04-14 11:25:00'),
('HD-20260415-015', 'CB002', 1, 200000, 200000, '2026-04-15 13:10:00'),
('HD-20260416-016', 'CB002', 1, 200000, 200000, '2026-04-16 18:55:00'),
('HD-20260417-017', 'CB002', 1, 200000, 200000, '2026-04-17 12:15:00'),
('HD-20260418-018', 'CB002', 1, 200000, 200000, '2026-04-18 19:20:00'),
('HD-20260419-019', 'CB002', 1, 200000, 200000, '2026-04-19 11:35:00'),
('HD-20260420-020', 'CB002', 1, 200000, 200000, '2026-04-20 19:15:00')
ON DUPLICATE KEY UPDATE quantity=VALUES(quantity), unit_price=VALUES(unit_price), line_amount=VALUES(line_amount), callDateTime=VALUES(callDateTime);

-- End of script
