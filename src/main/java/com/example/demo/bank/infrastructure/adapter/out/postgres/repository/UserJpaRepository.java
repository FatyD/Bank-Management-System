package com.example.demo.bank.infrastructure.adapter.out.postgres.repository;

import com.example.demo.bank.infrastructure.adapter.out.postgres.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
}

