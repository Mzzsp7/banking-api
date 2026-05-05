package com.miguel.banking_api.service;

import com.miguel.banking_api.entity.Transaction;
import com.miguel.banking_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<Transaction> getByAccount(Long accountId,
                                          String type,
                                          LocalDateTime start,
                                          LocalDateTime end) {

        //  NORMALIZA O TYPE
        if (type != null) {
            type = type.toUpperCase();
        }

        //  FILTRO COMPLETO (tipo + data)
        if (type != null && start != null && end != null) {
            return repository.findByAccountIdAndTypeAndDateBetween(
                    accountId, type, start, end
            );
        }

        //  FILTRO POR TIPO
        if (type != null) {
            return repository.findByAccountIdAndType(accountId, type);
        }

        //  FILTRO POR DATA
        if (start != null && end != null) {
            return repository.findByAccountIdAndDateBetween(
                    accountId, start, end
            );
        }

        //  SEM FILTRO
        return repository.findByAccountId(accountId);
    }
}