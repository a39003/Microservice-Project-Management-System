DROP DATABASE IF EXISTS Project_db;
CREATE DATABASE Project_db;
USE Project_db;

-- USERS
DROP TABLE IF EXISTS Project_db;
CREATE TABLE Projects (
    ProjectsID INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    start_date DATE,
    end_date DATE,
    created_by INT UNSIGNED,
    created_at DATETIME DEFAULT NOW()
);