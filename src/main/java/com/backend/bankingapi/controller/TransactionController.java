package com.backend.bankingapi.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    // GET - Retrieving all transactions
    @GetMapping
    public ResponseEntity<List<String>> getAllAccounts() {
        List<String> transactions = new ArrayList<>();
        transactions.add("Deposited $ in checking account");
        transactions.add("Withdrawal $ from checking account");
        return ResponseEntity.ok(transactions);
    }

    // GET - Retrieve transactions by id
    @GetMapping("/{id}")
    public ResponseEntity<String> getTransactionById(@PathVariable Long id) {
       return ResponseEntity.ok("Account with ID: " + id);
    }

    // POST - Creating a transaction
    @PostMapping
    public ResponseEntity<String> createTransaction(@RequestBody String accountData) {
        return ResponseEntity.status(HttpStatus.CREATED).body("Account with ID: " + accountData);
    }
}
