package com.backend.bankingapi.entities;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
@Table()
// Table needs to be created in the db
public class AccountUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @Column(nullable = false, name = "first_name")
    private String firstName;

    @Column(nullable = false, name = "last_name")
    private String lastName;

    @Column(nullable = false, name = "email")
    private String email;

    @Column(nullable = false, name = "username")
    private String username;

    @Column(nullable = false, name = "password")
    private String password;

    public AccountUser(Long accountId, String firstName, String lastName, String email, String username, String password) {
        this.accountId = accountId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public AccountUser() {

    }


}
