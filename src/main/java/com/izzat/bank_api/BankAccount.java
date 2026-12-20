package com.izzat.bank_api;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BankAccount {
    @Id private String id;
    private String owner;
    private double balance;

    protected BankAccount() {}

    public BankAccount(String id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0 ) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance is " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }else if (amount > balance) {
            throw new IllegalStateException("Insufficient funds. Current balance is " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". New balance is " + balance);
        }
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

}