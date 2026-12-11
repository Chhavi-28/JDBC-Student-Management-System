
# JDBC Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

## Features
- Add a new student
- View all students
- Search student by ID
- Update student course
- Delete student
- Menu-driven console interface

## Technologies Used
- Java
- JDBC
- MySQL
- Maven
- HikariCP

## Project Structure
- Student.java: Student model class
- StudentDAO.java: Database operations
- DBConnection.java: Database connectivity
- Main.java: Application menu
- HikariCPConnection.java: Connection pooling

## Setup Instructions

1. Clone this repository.
2. Create a MySQL database named `backend_practice`.
3. Create the required `students` table.
4. Configure your MySQL username and password in DBConnection.java.
5. Run the project using Maven.

CREATE DATABASE backend_practice;

USE backend_practice;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100)
);


## Learning Outcomes
- JDBC connectivity
- CRUD operations
- PreparedStatement
- ResultSet
- DAO design pattern
- Connection pooling

## Project Screenshots

### Main Menu
![Main Menu](screenshots/main-menu.png)

### View All Students
![View Students](screenshots/view-students.png)

### CRUD Operations
![CRUD Operations](screenshots/crud-operations.png)

