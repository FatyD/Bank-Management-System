package com.example.demo.bank.domain.ports.out;

import com.example.demo.bank.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {

    User save(User user);

    Optional<User> findById(UUID id);
}

