package com.izzat.bank_api;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Bank {
    private final AccountRepository accountRepo;

    public Bank(AccountRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    public void createAccount(String id, String owner, double initialBalance) {
        if (accountRepo.existsById(id)) {
            throw new IllegalArgumentException("Account with ID " + id + " already exists.");
        }
        BankAccount account = new BankAccount(id, owner, initialBalance);
        accountRepo.save(account);
    }

    public BankAccount getAccount(String id) {
        return accountRepo.findById(id).orElseThrow(() -> new AccountNotFoundException("Account with ID " + id + " does not exist."));
    }

    @Transactional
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
        accountRepo.save(fromAccount);
        accountRepo.save(toAccount);

        return new TransferResponse(fromId, toId, amount, fromAccount.getBalance(), toAccount.getBalance());
    }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount account : accountRepo.findAll()) {
            total += account.getBalance();
        }
        return total;
    }
}
