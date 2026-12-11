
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

## Learning Outcomes
- JDBC connectivity
- CRUD operations
- PreparedStatement
- ResultSet
- DAO design pattern
- Connection pooling
