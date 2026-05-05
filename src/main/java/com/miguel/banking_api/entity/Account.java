package com.miguel.banking_api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ownerName;
    private BigDecimal balance;
    public Account () {}

    public Long getId() {
        return id;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
