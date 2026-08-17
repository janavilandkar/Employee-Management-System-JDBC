# Employee Management System

A console-based **Employee Management System** developed using **Java, JDBC, and MySQL**. The application allows users to perform basic employee CRUD operations through a menu-driven interface.

## Features

* Add new employees
* Update employee salary and location
* Delete employees
* View all employees
* Search employee by ID
* MySQL database connectivity using JDBC

## Technologies Used

* Java
* JDBC
* MySQL
* Eclipse IDE
* MySQL Connector/J

## Project Structure

```text
src
├── com.myApp
│   └── EmpApp.java
├── com.myApp.dao
│   ├── EmployeeDao.java
│   └── EmployeeDaoImpl.java
├── com.myApp.model
│   └── Employee.java
└── com.myApp.util
    └── CreateConnection.java
```

## Database Setup

Create a MySQL database and an `employee_db` table:

```sql
CREATE DATABASE employee_management;

USE employee_management;

CREATE TABLE employee_db (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    location VARCHAR(100),
    salary FLOAT
);
```

Update the database name and MySQL password in `CreateConnection.java`:

```java
jdbc:mysql://localhost:3306/YOUR_DATABASE
```

## How to Run

1. Open the project in Eclipse.
2. Configure MySQL and MySQL Connector/J.
3. Update the database credentials.
4. Run `EmpApp.java`.
5. Select an option from the menu to manage employees.

## Author

**Janavi Landkar**
