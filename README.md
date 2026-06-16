# Java JDBC MySQL Project

This project demonstrates how to connect a Java application to a MySQL database using JDBC and Maven.

## Technologies Used

* Java
* JDBC
* MySQL
* Maven
* VS Code

## Database

Database Name:

```sql
springboot
```

Table Name:

```sql
employee
```

### Employee Table Structure

```sql
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Features

* Connect to MySQL Database
* Insert Employee Records using PreparedStatement
* Retrieve Employee Records
* Update Employee Records
* Delete Employee Records

## Project Structure

```text
javaJDBC
├── pom.xml
├── README.md
└── src
    └── main
        └── java
            └── com
                └── example
                    ├── DBConnection.java
                    ├── EmployeeDB.java
                    ├── InsertEmployee.java
                    ├── UpdateEmployee.java
                    └── DeleteEmployee.java
```

## MySQL Dependency

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.6.0</version>
</dependency>
```

## How to Run

1. Clone the repository.
2. Open the project in VS Code.
3. Configure MySQL username and password in `DBConnection.java`.
4. Run the Java classes.


