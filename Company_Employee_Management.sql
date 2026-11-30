
-- 1. Create Database
CREATE DATABASE IF NOT EXISTS company_db;

-- 2. Select Database
USE company_db;

-- 3. Delete old table
DROP TABLE IF EXISTS employees;

-- 4. Create Employees Table
CREATE TABLE employees (
    employee_id INT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DOUBLE
);

-- 5. Insert One Employee Record
INSERT INTO employees
(employee_id, employee_name, designation, department, salary)
VALUES
(101, 'Kavya', 'Developer', 'IT', 35000);

-- 6. Display Employees With Salary Greater Than 30000
SELECT * FROM employees
WHERE salary > 30000;

-- 7. Delete Employee With ID 105
DELETE FROM employees
WHERE employee_id = 105;

-- 8. Display All Employees
SELECT * FROM employees;

-- 9. Check Table Structure
DESC employees;
