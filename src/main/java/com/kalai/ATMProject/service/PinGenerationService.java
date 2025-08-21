package com.kalai.ATMProject.service;

import com.kalai.ATMProject.model.AccBalance;
import com.kalai.ATMProject.model.AccHolder;
import com.kalai.ATMProject.model.AccPin;
import com.kalai.ATMProject.repository.AccBalanceRepo;
import com.kalai.ATMProject.repository.AccHolderRepo;
import com.kalai.ATMProject.repository.AccPinRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PinGenerationService {

    @Autowired
    private AccPinRepo accPinRepo;

    @Autowired
    private AccBalanceRepo accBalanceRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;


    public AccPin generatePin(AccPin pin){
        pin.setPin_number(passwordEncoder.encode(pin.getPin_number()));
        return accPinRepo.save(pin);
    }

    public AccBalance addBalance(AccBalance balance){
        return accBalanceRepo.save(balance);
    }

    public AccPin findPin(String acc_no) {
        return accPinRepo.findById(acc_no).orElse(null);
    }

    public String verify(AccPin user){
        Authentication authentication =
                authenticationManager.authenticate
                        (new UsernamePasswordAuthenticationToken(user.getAccount_number() , user.getPin_number()));

        if(authentication.isAuthenticated()){
            return jwtService.generateToken(user.getAccount_number());
        }
        return "Token Generation Failed";
    }

}
