CREATE DATABASE studentss_db;
USE studentss_db;
CREATE TABLE studentss (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);
INSERT INTO studentss
(student_name, email, department, age, marks)
VALUES
('Arun', 'arun@gmail.com', 'CSE', 20, 85.50),
('Bala', 'bala@gmail.com', 'ECE', 21, 75.00),
('Anitha', 'anitha@gmail.com', 'CSE', 19, 92.00),
('David', 'david@gmail.com', 'IT', 22, 68.50),
('Priya', 'priya@gmail.com', 'CSE', 20, 88.00),
('Kiran', 'kiran@gmail.com', 'EEE', 23, 55.00),
('Akhil', 'akhil@gmail.com', 'IT', 18, 79.50),
('Divya', 'divya@gmail.com', 'ECE', 21, 95.00),
('Manoj', 'manoj@gmail.com', 'CSE', 22, 60.00),
('Asha', 'asha@gmail.com', 'IT', 19, 82.50);
SELECT * FROM studentss;
-- EMPLOYEE MANAGEMENT DATABASE
CREATE DATABASE company_dbb;
USE company_dbb;
CREATE TABLE employeess (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);
INSERT INTO employeess VALUES
('Ravi', 'Developer', 'IT', 55000, '2023-05-10'),
('Sita', 'Manager', 'HR', 65000, '2022-03-15'),
('Kumar', 'Analyst', 'Finance', 45000, '2024-02-20'),
('Priya', 'Developer', 'IT', 60000, '2024-06-01'),
('Rahul', 'Accountant', 'Finance', 35000, '2023-08-12'),
('Anu', 'HR Executive', 'HR', 40000, '2024-01-15'),
('Vijay', 'Tester', 'IT', 42000, '2025-02-10'),
('Meena', 'Manager', 'Sales', 70000, '2021-11-05'),
('Arun', 'Developer', 'IT', 38000, '2025-04-18'),
('Divya', 'Accountant', 'Finance', 50000, '2024-09-25');

SELECT * FROM employeess;


--  PRODUCT INVENTORY DATABASE

CREATE DATABASE inventory_db;
USE inventory_db;

CREATE TABLE productss (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);

INSERT INTO productss VALUES
('Smart Phone', 'Electronics', 15000, 20, 'Samsung'),
('Office Chair', 'Furniture', 4500, 8, 'Urban Company'),
('Laptop', 'Electronics', 55000, 12, 'HP'),
('Study Table', 'Furniture', 6000, 5, 'Wood World'),
('Head Phone', 'Electronics', 1200, 30, 'Boat'),
('Water Bottle', 'Accessories', 300, 50, 'Milton'),
('Keyboard', 'Electronics', 800, 15, 'Dell'),
('Sofa', 'Furniture', 25000, 0, 'Home Decor'),
('Phone Case', 'Accessories', 500, 25, 'Mobile Hub'),
('Monitor', 'Electronics', 9000, 7, 'LG');
SELECT * FROM productss;
SELECT product_name, price FROM productss;
-- STUDENT MARKS ANALYSIS
USE studentss_db;
SELECT * FROM studentss WHERE marks > 80;
SELECT * FROM studentss WHERE age BETWEEN 18 AND 22;
SELECT * FROM studentss WHERE department = 'CSE';
SELECT * FROM studentss WHERE marks BETWEEN 60 AND 90;
SELECT * FROM studentss WHERE student_name LIKE 'A%';
-- TASK 5: EMPLOYEE SALARY FILTERING
USE company_dbb;
SELECT * FROM employeess WHERE salary > 40000;
SELECT * FROM employeess WHERE department = 'IT';
SELECT * FROM employeess WHERE salary BETWEEN 30000 AND 60000;
SELECT * FROM employeess WHERE department IN ('HR', 'Finance');
SELECT * FROM employeess WHERE joining_date > '2024-01-01';
-- TASK 6: PRODUCT SEARCH SYSTEM
USE inventory_db;
SELECT * FROM productss WHERE price > 1000;
SELECT * FROM productss WHERE quantity < 10;
SELECT * FROM productss
WHERE category IN ('Electronics', 'Furniture');
SELECT * FROM productss WHERE product_name LIKE '%Phone%';
SELECT * FROM productss WHERE price BETWEEN 500 AND 5000;
-- TASK 7: EMPLOYEE SALARY SORTING
USE company_dbb;
SELECT * FROM employeess ORDER BY salary ASC;
SELECT * FROM employeess ORDER BY salary DESC;
SELECT * FROM employeess ORDER BY salary DESC LIMIT 5;
SELECT * FROM employeess ORDER BY employee_name ASC;
SELECT * FROM employeess ORDER BY joining_date DESC;
-- TASK 8: PRODUCT PRICE MANAGEMENT
USE inventory_db;
UPDATE productss SET price = price * 1.10;
UPDATE productss SET quantity = 40 WHERE product_id = 1;
UPDATE productss SET category = 'Accessories'
WHERE product_id = 3;
DELETE FROM productss WHERE quantity = 0;
SELECT * FROM productss ORDER BY price ASC;
-- TASK 9: STUDENT RECORD MODIFICATION
USE studentss_db;
UPDATE studentss SET marks = 90 WHERE student_id = 1;
UPDATE studentss SET department = 'IT' WHERE student_id = 2;
DELETE FROM studentss WHERE student_id = 10;
UPDATE studentss SET marks = marks + 5;
SELECT * FROM studentss ORDER BY marks DESC;
-- TASK 10: STUDENT PERFORMANCE ANALYSIS
USE studentss_db;
SELECT COUNT(*) AS total_students FROM studentss;
SELECT AVG(marks) AS average_marks FROM studentss;
SELECT MAX(marks) AS highest_marks FROM studentss;
SELECT MIN(marks) AS lowest_marks FROM studentss;
SELECT SUM(marks) AS total_marks FROM studentss;
SELECT department, COUNT(*) AS total_studentss
FROM studentss
GROUP BY department;
SELECT department, AVG(marks) AS average_marks
FROM studentss
GROUP BY department;
