package com.kalai.ATMProject.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


public class UserPrinciple implements UserDetails {

    private AccPin accPin;

    public UserPrinciple(AccPin accPin) {
        this.accPin = accPin;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return accPin.getPin_number();
    }

    @Override
    public String getUsername() {
        return accPin.getAccount_number();
    }
}
