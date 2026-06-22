# 🏦 ATM Banking System

A console-based Java Banking Application developed using Object-Oriented Programming principles and layered architecture. The system allows users to create bank accounts, securely authenticate, perform banking transactions, and view transaction history through a professional ATM-style interface.

---

## 🚀 Features

* Multi-User Account Creation
* Secure Login Authentication
* Balance Inquiry
* Deposit Money
* Withdraw Money
* Change PIN
* Mini Statement Generation
* Account Details Management
* Transaction History Tracking
* CSV-Based Data Persistence
* Menu-Driven Console Interface
* Maven-Based Project Structure
* Modular Layered Architecture

---

## ⚙️ Core Functionality

### 👤 Account Creation

Users can create their own bank account by providing:

* Full Name
* Account Number
* PIN
* Opening Balance

### 🔐 Secure Login

Users authenticate using:

* Account Number
* PIN

### 💰 Deposit Money

Allows users to deposit funds into their account while updating stored account information.

### 💸 Withdraw Money

Allows withdrawals with validation for sufficient account balance.

### 📊 Balance Inquiry

Displays the current available balance for the authenticated user.

### 📝 Mini Statement

Displays recent transaction history including:

* Deposits
* Withdrawals
* Transaction Date & Time

### 🔑 PIN Management

Users can securely update their account PIN.

### 📁 Persistent Storage

Account and transaction data are stored locally using CSV files.

---

## 🏗️ Application Workflow

```text
Main
 │
 ▼
ATMConsoleUI
 │
 ├── Create Account
 │      │
 │      ▼
 │   ATMService
 │      │
 │      ▼
 │ FileAccountRepository
 │
 ├── Login
 │      │
 │      ▼
 │ AuthenticationService
 │
 ├── Dashboard
 │      │
 │      ├── Check Balance
 │      ├── Deposit Money
 │      ├── Withdraw Money
 │      ├── Mini Statement
 │      ├── Account Details
 │      └── Change PIN
 │
 └── Logout
```

---

## 📂 Project Structure

```text
atm-banking-system
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.bank
│   │   │
│   │   │   ├── app
│   │   │   │   └── Main.java
│   │   │
│   │   │   ├── model
│   │   │   │   ├── BankAccount.java
│   │   │   │   ├── Transaction.java
│   │   │   │   └── TransactionType.java
│   │   │
│   │   │   ├── repository
│   │   │   │   ├── AccountRepository.java
│   │   │   │   ├── FileAccountRepository.java
│   │   │   │   ├── TransactionRepository.java
│   │   │   │   └── FileTransactionRepository.java
│   │   │
│   │   │   ├── service
│   │   │   │   ├── AccountService.java
│   │   │   │   ├── AuthenticationService.java
│   │   │   │   └── ATMService.java
│   │   │
│   │   │   ├── exception
│   │   │   │   ├── InvalidAmountException.java
│   │   │   │   └── InsufficientBalanceException.java
│   │   │
│   │   │   ├── ui
│   │   │   │   └── ATMConsoleUI.java
│   │   │
│   │   │   └── util
│   │   │       ├── ConsoleUtil.java
│   │   │       └── InputValidator.java
│   │   │
│   │   └── resources
│
├── accounts.csv
├── transactions.csv
├── pom.xml
└── README.md
```

---

## 🛠️ Tech Stack

| Technology            | Purpose                       |
| --------------------- | ----------------------------- |
| Java                  | Core Application Development  |
| Maven                 | Build & Dependency Management |
| OOP                   | Application Design            |
| File Handling         | Data Persistence              |
| Collections Framework | Data Processing               |
| VS Code               | Development Environment       |

---

## 🧩 Design Principles

* Object-Oriented Programming
* Separation of Concerns
* Layered Architecture
* Repository Pattern
* Reusable Components
* Clean Code Practices
* Modular Design

---

## ▶️ How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd atm-banking-system
```

### Compile Project

```bash
mvn clean compile
```

### Run Application

```bash
mvn exec:java
```

---

## 📸 Sample Execution

```text
======================================
 ATM BANKING SYSTEM
======================================

1. Create Account
2. Login
3. Exit

Select Option : 2

======================================
 LOGIN
======================================

Account Number : ACC0512
PIN : 2107

Login Successful.

======================================
 ATM DASHBOARD
======================================

Welcome, JANANI P

1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Mini Statement
5. Account Details
6. Change PIN
7. Logout
```

---

## 📊 Sample Mini Statement

```text
======================================
 MINI STATEMENT
======================================

2026-06-23 | DEPOSIT   | Rs. 500.00
2026-06-23 | WITHDRAW  | Rs. 200.00
2026-06-23 | DEPOSIT   | Rs. 1000.00
```

---

## 🎯 Future Enhancements

* Money Transfer Between Accounts
* Admin Dashboard
* Transaction IDs
* Account Locking After Failed Attempts
* Password Encryption
* JUnit Test Coverage
* Logging Framework Integration
* JDBC + MySQL Database
* Spring Boot REST API
* Docker Deployment
* Web-Based User Interface

---

## 📈 Learning Outcomes

This project demonstrates practical implementation of:

* Java OOP Concepts
* Exception Handling
* File Persistence
* Repository Pattern
* Service Layer Design
* Console UI Development
* Maven Project Management
* Software Architecture Fundamentals

---

### Developed with Java ☕ and a passion for building scalable banking applications.
