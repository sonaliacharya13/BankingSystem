# BankingSystem

## Project Overview
This project is a console-based Banking System developed using Java. The purpose of this project is to simulate basic banking operations while practicing core Java programming, Object-Oriented Programming (OOP), and database connectivity using JDBC.

The system allows users to create bank accounts, log in securely using an account number and PIN, perform financial transactions, and view transaction history. All account data and transactions are stored in a MySQL database, making the system capable of persistent data storage.

## Features
- Create a new bank account
- Secure login using account number and PIN
- Deposit money
- Withdraw money
- Check account balance
- Transfer money between accounts
- View transaction history
- Data stored in MySQL database

## Technologies Used
- Java
- JDBC (Java Database Connectivity)
- MySQL
- Object-Oriented Programming (OOP)

## Project Structure
Account.java  
Stores account-related information.

Bank.java  
Contains the core banking operations such as deposit, withdrawal, transfer, and transaction management.

BankingSystem.java  
Contains the main method and provides the menu-driven console interface for user interaction.

DBConnection.java  
Handles the connection between the Java application and the MySQL database using JDBC.

## Database Tables

### accounts
Stores user account details.

Columns:
- account_number
- name
- pin
- balance

### transactions
Stores transaction history for each account.

Columns:
- transaction_id
- account_number
- type
- amount
- date_time

## How It Works
1. The user runs the program.
2. The system displays a menu with options such as create account, login, and exit.
3. When an account is created, the details are stored in the MySQL database.
4. After login, users can perform banking operations such as deposit, withdrawal, balance check, transfer, and transaction history.
5. Every transaction is recorded in the transactions table.

## Learning Objectives
This project helped in understanding:
- Java OOP concepts
- JDBC database connectivity
- SQL queries (INSERT, SELECT, UPDATE)
- PreparedStatement usage
- Building a simple backend system

## Future Improvements
- Add a graphical user interface (GUI)
- Build a web-based version using Spring Boot
- Add better security for user authentication
- Implement more advanced banking features

## Author
Sonali Acharya
