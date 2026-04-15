package com.stockwave.backend.repositories;

import com.stockwave.backend.models.Transaction;
import com.stockwave.backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findTransactionsByUser(User user);
}
