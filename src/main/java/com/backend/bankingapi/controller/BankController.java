package com.backend.bankingapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/banktest/test")
public class BankController {

    @PostMapping("/api/test1")
    public String test(){
        return "This is a test for the rest controller";
    }

    @GetMapping
    public String test2(){
        return "This is a test for the rest controller";
    }
}
