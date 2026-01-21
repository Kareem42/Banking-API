package com.backend.bankingapi.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    @GetMapping
    public ResponseEntity<List<String>> getAllAccounts() {
        List<String> transactions = new ArrayList<>();
        transactions.add("Checking Account");
        transactions.add("Savings Account");
        return ResponseEntity.ok(transactions);
    }

//    @PostMapping
//    public String createTransaction(@RequestBody String transactionData){
//        return "Transaction created";
//    }
}
