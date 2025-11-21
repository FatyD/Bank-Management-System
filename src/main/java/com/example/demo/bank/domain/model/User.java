package com.example.demo.bank.domain.model;

import java.util.UUID;

public class User {

    private UUID id;
    private String username;
    private String email;
    private String passwordHash;
    private Role role;
    private UserStatus status;
    private BankAccount account;

    public User(UUID id,
                String username,
                String email,
                String passwordHash,
                Role role,
                UserStatus status,
                BankAccount account) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.status = status;
        this.account = account;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public BankAccount getAccount() {
        return account;
    }

    public void setAccount(BankAccount account) {
        this.account = account;
    }
}

