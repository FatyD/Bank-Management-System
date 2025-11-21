package com.example.demo.bank.infrastructure.adapter.in.rest;

import com.example.demo.bank.application.dto.RegisterUserRequest;
import com.example.demo.bank.application.dto.UserResponse;
import com.example.demo.bank.application.mapper.BankDtoMapper;
import com.example.demo.bank.domain.model.User;
import com.example.demo.bank.domain.ports.in.BlockUserUseCase;
import com.example.demo.bank.domain.ports.in.RegisterUserUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final RegisterUserUseCase registerUserUseCase;
    private final BlockUserUseCase blockUserUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase,
                          BlockUserUseCase blockUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.blockUserUseCase = blockUserUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        RegisterUserUseCase.RegisterUserCommand command =
                new RegisterUserUseCase.RegisterUserCommand(
                        request.getUsername(),
                        request.getEmail(),
                        request.getPassword(),
                        request.getRole(),
                        BankDtoMapper.parseCurrency(request.getCurrency()),
                        request.getInitialDeposit()
                );

        User user = registerUserUseCase.register(command);
        UserResponse response = BankDtoMapper.toUserResponse(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/{userId}/block")
    public ResponseEntity<Void> block(@PathVariable UUID userId) {
        blockUserUseCase.block(new BlockUserUseCase.BlockUserCommand(userId));
        return ResponseEntity.noContent().build();
    }
}

