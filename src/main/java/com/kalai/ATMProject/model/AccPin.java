package com.kalai.ATMProject.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
public class AccPin {

    @Id
    @Column(name = "account_number")
    private String accountNumber;

    @NotBlank
    private String pin_number;

    public String getAccount_number() {
        return accountNumber;
    }

    public void setAccount_number(String account_number) {
        this.accountNumber = account_number;
    }

    public String getPin_number() {
        return pin_number;
    }

    public void setPin_number(String pin_number) {
        this.pin_number = pin_number;
    }

    @Override
    public String toString() {
        return "AccPin{" +
                "account_number='" + accountNumber + '\'' +
                ", pin_number='" + pin_number + '\'' +
                '}';
    }
}
