package com.izzat.bank_api;
import java.util.Map;
import java.util.HashMap;
import org.springframework.stereotype.Service;

@Service
public class Bank {
    private Map<String, BankAccount> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void createAccount(String id, String owner, double initialBalance) {
        if (accounts.containsKey(id)) {
            throw new IllegalArgumentException("Account with ID " + id + " already exists.");
        }
        BankAccount account = new BankAccount(owner, initialBalance);
        accounts.put(id, account);
    }

    public BankAccount getAccount(String id) {
        if (!accounts.containsKey(id)) {
            throw new AccountNotFoundException("Account with ID " + id + " does not exist.");
        }
        return accounts.get(id);
    }

    public TransferResponse transfer(String fromId, String toId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Accounts must have different Ids.");
        }

        BankAccount fromAccount = getAccount(fromId);
        if (fromAccount.getBalance() < amount) {
            throw new IllegalStateException("Insufficient funds in account " + fromId);
        }

        BankAccount toAccount = getAccount(toId);
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

        return new TransferResponse(fromId, toId, amount, fromAccount.getBalance(), toAccount.getBalance());
    }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount account : accounts.values()) {
            total += account.getBalance();
        }
        return total;
    }
}
