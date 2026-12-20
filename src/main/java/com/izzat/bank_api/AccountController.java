package com.izzat.bank_api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final Bank bank;

    public AccountController(Bank bank) {
        this.bank = bank;
    }

    @GetMapping("/{id}")
    public AccountResponse getAccount(@PathVariable String id) {
        BankAccount account = bank.getAccount(id);
        return new AccountResponse(id, account.getOwner(), account.getBalance());
    }
    
    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest req) {

        bank.createAccount(req.id(), req.owner(), req.initialBalance());

        BankAccount account = bank.getAccount(req.id());
        AccountResponse response = new AccountResponse(req.id(), account.getOwner(), account.getBalance());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest req) {

        return ResponseEntity.ok(bank.transfer(req.fromId(), req.toId(), req.amount()));
    }
    
    
}
