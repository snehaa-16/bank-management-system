# Bank Account Management System

A menu-driven console application in Java that demonstrates Object-Oriented Programming concepts.

## Features
- Create Savings and Current accounts
- Deposit, withdraw and transfer money
- Check balance and view all accounts
- Add interest to Savings accounts
- Input validation and exception handling (invalid amounts, duplicate account numbers, insufficient balance)

## OOP Concepts Used
- **Classes & Objects** - Account, Bank
- **Inheritance** - SavingsAccount and CurrentAccount extend Account
- **Method Overriding** - each account type has its own withdraw() rules
- **Encapsulation** - private fields with getters
- **Custom Exception** - InsufficientBalanceException
- **Collections** - HashMap to store accounts

## Account Rules
- Savings: minimum balance of Rs. 500 must be maintained
- Current: overdraft up to Rs. 5000 allowed

## How to Run
```
javac *.java
java Main
```

## Technologies
Java, OOP, Collections (HashMap), Exception Handling
