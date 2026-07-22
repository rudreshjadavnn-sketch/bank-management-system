package com.bank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "current_account")
public class CurrentAccount extends Account {

    @Column(name = "overdraft_limit")
    private Double overdraftLimit;

    public CurrentAccount() {
        this.overdraftLimit = 10000.0; // Default overdraft limit
    }

    public CurrentAccount(Double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public Double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(Double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
}