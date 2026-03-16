package com.backend.bankingapi.dto;

public record AccountRequest(
        Long accountId,
        String firstName,
        String lastName,
        String email,
        String username,
        String password
) {
}
