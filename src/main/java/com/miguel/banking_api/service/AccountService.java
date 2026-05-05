package com.miguel.banking_api.service;

import com.miguel.banking_api.dto.AccountResponse;
import com.miguel.banking_api.entity.Account;
import com.miguel.banking_api.entity.Transaction;
import com.miguel.banking_api.exception.BusinessException;
import com.miguel.banking_api.repository.AccountRepository;
import com.miguel.banking_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repository;
    private final TransactionRepository transactionRepository;

    //  APENAS UM CONSTRUTOR
    public AccountService(AccountRepository repository,
                          TransactionRepository transactionRepository) {
        this.repository = repository;
        this.transactionRepository = transactionRepository;
    }

    //  CONVERSOR
    private AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getOwnerName(),
                account.getBalance()
        );
    }

    //  Criar conta
    public AccountResponse createAccount(String name) {
        Account account = new Account();
        account.setOwnerName(name);
        account.setBalance(BigDecimal.ZERO);
        return toResponse(repository.save(account));
    }

    //  Listar contas
    public List<AccountResponse> listAccounts() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    //  Depositar
    public AccountResponse deposit(Long id, BigDecimal value) {
        Account account = repository.findById(id).orElseThrow();

        account.setBalance(account.getBalance().add(value));

        //  SALVA TRANSAÇÃO
        transactionRepository.save(
                new Transaction(id, "DEPOSIT", value)
        );

        return toResponse(repository.save(account));
    }

    //  Sacar
    public AccountResponse withdraw(Long id, BigDecimal value) {
        Account account = repository.findById(id).orElseThrow();

        if (account.getBalance().compareTo(value) < 0) {
            throw new BusinessException("Saldo insuficiente");
        }

        account.setBalance(account.getBalance().subtract(value));

        //  SALVA TRANSAÇÃO
        transactionRepository.save(
                new Transaction(id, "WITHDRAW", value)
        );

        return toResponse(repository.save(account));
    }
}