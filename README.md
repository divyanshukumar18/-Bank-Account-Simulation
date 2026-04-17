# Bank Account Simulation

This repository contains a simple Java program that simulates bank account operations using object-oriented design.

## Features
- `Account` class with deposit and withdraw methods
- Balance tracking and validation
- Transaction history recording for deposits and withdrawals
- Console-based simulation with sample operations

## Build and Run
From the project root:

```bash
javac -d out src/com/bank/*.java
java -cp out com.bank.BankSimulator
```

## Interactive Input
When you run the program, it will prompt you for:
- account holder name
- account number
- initial balance

Then it will show a simple menu allowing you to:
1. Deposit
2. Withdraw
3. Finish and print statement

Example input flow:

```text
Enter account holder name: Priya Sharma
Enter account number: ACCT123456
Enter initial balance: 500
Select an action:
1. Deposit
2. Withdraw
3. Finish and print statement
Choose an option: 1
Enter deposit amount: 250
```
