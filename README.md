# Week 11 SQL Final Project

This project is a menu-driven Java application that connects to a MySQL database. The purpose of this assignment was to implement update and delete functionality as part of CRUD operations.

## Features

- List all projects
- Select a current project
- Display project details
- Update project information
- Delete a project by ID
- Handle invalid inputs with error messages

## Technologies Used

- Java
- Maven
- MySQL
- JDBC

## Project Structure

- `ProjectsApp.java` – main menu-driven application
- `ProjectService.java` – handles business logic
- `ProjectDao.java` – communicates with the database
- `Project.java` – represents a project entity
- `DbConnection.java` – manages database connection
- `DbException.java` – custom exception handling
- `projects-schema.sql` – database schema and test data

## Database

The application connects to a MySQL database named `projects`.

The database includes the following tables:
- `project`
- `category`
- `material`
- `step`
- `project_category`

Foreign key relationships use `ON DELETE CASCADE`, so when a project is deleted, related records are also removed.

## How to Run

1. Start MySQL and open MySQL Workbench
2. Run the SQL script in `projects-schema.sql`
3. Make sure your database credentials match `DbConnection.java`
4. In the project folder, run:

```bash
mvn clean compile
mvn exec:java