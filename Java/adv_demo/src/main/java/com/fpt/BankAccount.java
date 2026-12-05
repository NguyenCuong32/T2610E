package com.fpt;

class BankAccount {
    private static int MAX_BALANCE = 1_000_000;
    private int balance;

    public void setBalance(int balance) {
        if (balance < 0 || balance > MAX_BALANCE) {
            throw new IllegalArgumentException("Balance must be between 0 and " + MAX_BALANCE);
        }
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public boolean deposit(int amount) {
        if (amount <= 0 || amount > MAX_BALANCE - balance) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

