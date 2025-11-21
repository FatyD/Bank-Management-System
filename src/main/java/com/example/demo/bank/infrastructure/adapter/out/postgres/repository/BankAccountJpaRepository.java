package com.example.demo.bank.infrastructure.adapter.out.postgres.repository;

import com.example.demo.bank.infrastructure.adapter.out.postgres.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BankAccountJpaRepository extends JpaRepository<BankAccountEntity, UUID> {
}

