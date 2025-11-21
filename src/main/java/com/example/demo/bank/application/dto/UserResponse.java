package com.example.demo.bank.application.dto;

import com.example.demo.bank.domain.model.Role;
import com.example.demo.bank.domain.model.UserStatus;

import java.util.UUID;

public class UserResponse {

    private UUID id;
    private String username;
    private String email;
    private Role role;
    private UserStatus status;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}

