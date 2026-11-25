package org.example.ex1.repository;

import org.example.ex1.model.BankUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BankUserRepository extends JpaRepository<BankUser, Integer> {
    Optional<BankUser> findByEmail(String email);
}
