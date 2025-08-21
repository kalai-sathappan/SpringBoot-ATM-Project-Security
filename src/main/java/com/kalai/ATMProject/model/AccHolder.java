package com.kalai.ATMProject.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity

public class AccHolder {

    @Id
    private String account_number;

    @NotNull
    @NotBlank
    private String account_holder_name;

    @NotNull
    @NotBlank
    private String account_type;

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public String getAccount_holder_name() {
        return account_holder_name;
    }

    public void setAccount_holder_name(String account_holder_name) {
        this.account_holder_name = account_holder_name;
    }

    public String getAccount_type() {
        return account_type;
    }

    public void setAccount_type(String account_type) {
        this.account_type = account_type;
    }

    @Override
    public String toString() {
        return "AccHolder{" +
                "account_number='" + account_number + '\'' +
                ", account_holder_name='" + account_holder_name + '\'' +
                ", account_type='" + account_type + '\'' +
                '}';
    }
}


