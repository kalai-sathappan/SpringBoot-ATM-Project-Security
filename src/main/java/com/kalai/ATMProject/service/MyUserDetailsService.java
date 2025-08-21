package com.kalai.ATMProject.service;

import com.kalai.ATMProject.model.AccPin;
import com.kalai.ATMProject.model.UserPrinciple;
import com.kalai.ATMProject.repository.AccPinRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private AccPinRepo accPinRepo;

    @Override
    public UserDetails loadUserByUsername(String account_number) throws UsernameNotFoundException {
        AccPin user = accPinRepo.findByAccountNumber(account_number);

        if(user == null){
            System.out.println("User not found");
            throw new UsernameNotFoundException("User not found");
        }

        return new UserPrinciple(user);
    }
}
