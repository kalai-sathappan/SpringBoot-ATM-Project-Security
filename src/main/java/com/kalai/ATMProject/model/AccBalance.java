package com.kalai.ATMProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity

public class AccBalance {

    @Id
    private String account_number;

    @NotNull
    @NotBlank
    private Double balance;

    public AccBalance() {
    }

    public AccBalance(String account_number, Double balance) {
        this.account_number = account_number;
        this.balance = balance;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "AccBalance{" +
                "account_number='" + account_number + '\'' +
                ", balance=" + balance +
                '}';
    }
}
