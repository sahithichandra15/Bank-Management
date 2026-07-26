# Bank Management System

A **Bank Management System** is a Java-based desktop application developed to simulate basic banking operations through a user-friendly graphical interface. The application allows users to create accounts, securely log in using a PIN, and perform essential banking transactions such as deposits, withdrawals, balance inquiries, and transaction history viewing. The project integrates Java with MySQL using JDBC and follows Object-Oriented Programming (OOP) principles for a modular and maintainable design.

---

## Features

- User Registration with personal details
- Secure Login using Account Number and PIN
- Deposit Money
- Withdraw Money with balance validation
- Check Current Account Balance
- View Transaction History
- Exception Handling for reliable execution
- Interactive GUI built with Java Swing and AWT

---

## Tech Stack

- **Programming Language:** Java
- **GUI:** Java Swing, AWT
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Concepts Used:** Object-Oriented Programming (Inheritance, Encapsulation, Abstraction), Exception Handling, File Handling

---

## Functional Modules

### 1. User Registration
- Collects customer information.
- Creates a new bank account.
- Stores customer details securely.

### 2. Login Module
- Authenticates users using their account number and PIN.
- Prevents unauthorized access.

### 3. Deposit Module
- Allows users to deposit money.
- Updates the account balance instantly.
- Records the transaction.

### 4. Withdraw Module
- Allows users to withdraw money.
- Prevents withdrawal if the balance is insufficient.
- Updates the database after successful withdrawal.

### 5. Balance Enquiry
- Displays the current account balance.

### 6. Transaction History
- Shows all previous deposits and withdrawals.
- Helps users track account activity.

---

## Database

The project uses **MySQL** as the backend database.

### Tables

- Customer Details
- Login Credentials
- Transactions

The database stores:

- Customer information
- Account credentials
- Deposits
- Withdrawals
- Transaction records

JDBC is used to establish a connection between Java and MySQL, enabling CRUD (Create, Read, Update, Delete) operations.

---

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Application Development |
| Swing | Graphical User Interface |
| AWT | GUI Components |
| MySQL | Database Management |
| JDBC | Java-Database Connectivity |
| File Handling | Data Storage |
| Exception Handling | Error Management |

---

## OOP Concepts Implemented

- Encapsulation
- Inheritance
- Abstraction
- Modular Programming

These concepts make the application easier to maintain, extend, and organize.

---

## Key Challenges

- Designing a secure PIN-based login system.
- Establishing database connectivity using JDBC.
- Maintaining transaction consistency after deposits and withdrawals.
- Preventing invalid operations such as overdrawing an account.
- Handling exceptions gracefully to improve user experience.

---

## Learning Outcomes

Through this project, I gained practical experience in:

- Java Programming
- Object-Oriented Programming
- Java Swing and AWT
- MySQL Database Design
- JDBC Integration
- Exception Handling
- File Handling
- SQL Queries
- GUI Development
- Building real-world desktop applications

---

## Future Enhancements

- Password encryption using hashing.
- Fund transfer between accounts.
- Admin dashboard.
- Interest calculation.
- ATM simulation.
- Online banking features.
- Email/SMS transaction notifications.
- Account statement export (PDF/Excel).

---

## How to Run

### Prerequisites

- Java JDK 8 or above
- MySQL Server
- MySQL Connector/J (JDBC Driver)
- Eclipse / IntelliJ IDEA / NetBeans

### Steps

1. Clone the repository.

```bash
git clone https://github.com/your-username/Bank-Management-System.git
```

2. Import the project into your Java IDE.

3. Create the MySQL database.

4. Import the SQL file.

5. Update the database username and password in the JDBC connection class (`Conn.java`).

6. Add the MySQL JDBC driver to the project.

7. Run `Login.java` to start the application.
