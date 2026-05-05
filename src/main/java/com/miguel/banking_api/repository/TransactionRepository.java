package com.miguel.banking_api.repository;

import com.miguel.banking_api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime; //
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByAccountIdAndType(Long accountId, String type);

    List<Transaction> findByAccountIdAndDateBetween(Long accountId,
                                                    LocalDateTime start,
                                                    LocalDateTime end);

    List<Transaction> findByAccountIdAndTypeAndDateBetween(Long accountId,
                                                           String type,
                                                           LocalDateTime start,
                                                           LocalDateTime end);
}