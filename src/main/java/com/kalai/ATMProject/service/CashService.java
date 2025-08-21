package com.kalai.ATMProject.service;

import com.kalai.ATMProject.model.AccBalance;
import com.kalai.ATMProject.repository.AccBalanceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CashService {

    @Autowired
    private AccBalanceRepo accBalanceRepo;

    public AccBalance cashDeposit(AccBalance accBalance){
        Double balance = getAccountBalance(accBalance.getAccount_number());
        accBalance.setBalance(balance+accBalance.getBalance());
        return accBalanceRepo.save(accBalance);
    }

    public AccBalance cashTaken(AccBalance accBalance){
        return accBalanceRepo.save(accBalance);
    }

    public AccBalance getAccount(String acc_no){
        return accBalanceRepo.findById(acc_no).orElse(null);
    }

    public Double getAccountBalance(String acc_no){
        AccBalance balance = accBalanceRepo.findById(acc_no).orElse(null);
        if(balance == null){
            return 0.0;
        }
        return balance.getBalance();
    }


}
