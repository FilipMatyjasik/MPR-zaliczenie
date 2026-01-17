package com.proj.s33527bank.users;

import java.math.BigDecimal;

public class User {
    private Long id;
    private BigDecimal balance;

    public User(Long id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
