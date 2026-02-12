package com.springlearning.kirana2.repository;

import com.springlearning.kirana2.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    boolean existsByOriginalTransactionId(String originalTransactionId);
}
