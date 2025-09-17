-- Create a database
CREATE DATABASE schooldb;

-- Switch to DB
\c schooldb;

-- Student Table
CREATE TABLE students (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          class_number VARCHAR(10) NOT NULL,
                          section VARCHAR(5) NOT NULL,
                          roll_number INT NOT NULL,
                          contact_details VARCHAR(255) NOT NULL
);

-- Teacher Table
CREATE TABLE teachers (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          subject VARCHAR(100) NOT NULL,
                          classes VARCHAR(255), -- store multiple classes as comma-separated or JSON
                          contact_details VARCHAR(255) NOT NULL
);
