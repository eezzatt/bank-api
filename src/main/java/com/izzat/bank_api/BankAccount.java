package com.izzat.bank_api;
import java.util.List;
import java.util.ArrayList;

public class BankAccount {
    private String owner;
    private double balance;
    private List<String> transactions;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount <= 0 ) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
        transactions.add("Deposited " + amount);
        System.out.println("Deposited " + amount + ". New balance is " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }else if (amount > balance) {
            throw new IllegalStateException("Insufficient funds. Current balance is " + balance);
        } else {
            balance -= amount;
            transactions.add("Withdrew " + amount);
            System.out.println("Withdrew " + amount + ". New balance is " + balance);
        }
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactions() {
        return List.copyOf(transactions);
    }

    public String getOwner() {
        return owner;
    }

}