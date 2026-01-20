package com.Assertion;

public class BankAccount {


        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive");
            }
            balance += amount;
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive");
            }
            if (amount > balance) {
                throw new IllegalArgumentException("Insufficient balance");
            }
            balance -= amount;
        }
        public double getBalance() {
            return balance;
        }
    }


    /*
LOGIC:
- BankAccount maintains a balance variable.
- deposit(amount):
    - Validates amount is positive.
    - Adds amount to balance.
- withdraw(amount):
    - Validates amount is positive.
    - Checks sufficient balance.
    - Deducts amount from balance.
- getBalance():
    - Returns current account balance.
*/


