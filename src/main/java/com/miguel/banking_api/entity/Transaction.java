package com.miguel.banking_api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long accountId;
    private String type; // Deposit
    private BigDecimal amount;
    private LocalDateTime date;

    public Transaction() {}
    public Transaction(Long accountId, String type, BigDecimal amount){
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }
    public Long getId() {return id;}
    public Long getAccountId() {return accountId;}
    public String getType() {return type;}
    public BigDecimal getAmount() {return amount;}
    public LocalDateTime getDate() {return date;}
}
