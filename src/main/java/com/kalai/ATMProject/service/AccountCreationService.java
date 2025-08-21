package com.kalai.ATMProject.service;

import com.kalai.ATMProject.model.AccHolder;
import com.kalai.ATMProject.repository.AccHolderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountCreationService {

    @Autowired
    private AccHolderRepo accHolderRepo;

    public AccHolder createAccount(AccHolder user) {
         return accHolderRepo.save(user);
    }

    public AccHolder findAccount(String acc_no) {
        return accHolderRepo.findById(acc_no).orElse(null);
    }

}
