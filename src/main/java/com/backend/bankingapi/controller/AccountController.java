package com.backend.bankingapi.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    // GET - Retrieve all accounts
    @GetMapping
    public ResponseEntity<List<String>> getAllAccounts() {
        List<String> accounts = new ArrayList<>();
        accounts.add("Checking Account");
        accounts.add("Savings Account");
        return ResponseEntity.ok(accounts);
    }

    // GET - Retrieve account by ID
    @GetMapping("/{id}")
    public ResponseEntity<String> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok("Account with ID: " + id);
    }

    // POST - Create new account
    @PostMapping
    public ResponseEntity<String> createAccount(@RequestBody String accountData){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Account created: " + accountData);
    }

    // PUT - Update account
    @PutMapping("/{id}")
    public ResponseEntity<String> updateAccount(@PathVariable Long id, @RequestBody String accountData){
        return ResponseEntity.ok("Account " + id + " updated with: " + accountData);
    }

    // DELETE - Delete account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        return ResponseEntity.ok("Account deleted: " + id);
    }
}
