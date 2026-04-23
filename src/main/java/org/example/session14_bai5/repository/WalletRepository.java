package org.example.session14_bai5.repository;

import org.example.session14_bai5.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}