package com.pronet.backend_cashout.repo;

import com.pronet.backend_cashout.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}