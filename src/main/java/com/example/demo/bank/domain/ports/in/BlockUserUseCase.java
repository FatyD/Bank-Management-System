package com.example.demo.bank.domain.ports.in;

import java.util.UUID;

public interface BlockUserUseCase {

    record BlockUserCommand(UUID userId) {
    }

    void block(BlockUserCommand command);
}

