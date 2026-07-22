package com.bank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "savings_account")
public class SavingsAccount extends Account {

    @Column(name = "interest_rate")
    private Double interestRate;

    public SavingsAccount() {
        this.interestRate = 4.0; // Default interest rate
    }

    public SavingsAccount(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }
}