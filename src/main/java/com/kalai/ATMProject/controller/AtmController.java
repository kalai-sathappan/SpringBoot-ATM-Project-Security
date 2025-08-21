package com.kalai.ATMProject.controller;

import com.kalai.ATMProject.model.AccBalance;
import com.kalai.ATMProject.model.AccHolder;
import com.kalai.ATMProject.model.AccPin;
import com.kalai.ATMProject.service.AccountCreationService;
import com.kalai.ATMProject.service.CashService;
import com.kalai.ATMProject.service.PinGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRange;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AtmController {

    @Autowired
    private AccountCreationService accountCreationService;

    @Autowired
    private PinGenerationService pinGenerationService;

    @Autowired
    private CashService cashService;

    private AccBalance accBalance;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PostMapping("/api/atm/pin")
    public ResponseEntity<?> pinGeneration(@RequestBody AccPin pin){
        try{

            AccHolder check1 = accountCreationService.findAccount(pin.getAccount_number());
            if(check1 == null){
                return new ResponseEntity<>("No account found , First create account!!", HttpStatus.NOT_FOUND);
            }

            AccPin check2 = pinGenerationService.findPin(pin.getAccount_number());

            if(check2 != null){
                return new ResponseEntity<>("Pin is already generated for this account number!!", HttpStatus.BAD_REQUEST);
            }

            AccPin generated = pinGenerationService.generatePin(pin);

            accBalance = new AccBalance(pin.getAccount_number() , 0.00);

            AccBalance balance_zero = pinGenerationService.addBalance(accBalance);

            return new ResponseEntity<>("For Acc.No : " + generated.getAccount_number() + "\npin is Generated!!\n" + "Your current account balance : " +  balance_zero.getBalance(),HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>("pin generation error"+e , HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("api/atm/cash")
    public ResponseEntity<?> cashTaken(@RequestBody Map<String,Object> data , Authentication authentication){
        try{
            String entered_acc = (String) data.get("account_number");
            String token_acc = authentication.getName();

            if(!entered_acc.equals(token_acc)){
                return new ResponseEntity<>("Access Denied , you can only " +
                        "access your account!!!\n"
                        +"Your account number : "+token_acc,HttpStatus.BAD_REQUEST);
            }

            AccHolder check1 = accountCreationService.findAccount((String)data.get("account_number"));
            if (check1 == null) {
                return new ResponseEntity<>("Account not exists, So first create a account!!", HttpStatus.NOT_FOUND);
            }

            AccPin check2 = pinGenerationService.findPin((String) data.get("account_number"));

            if (check2 == null) {
                return new ResponseEntity<>("Pin is not generated for this account number, So generate pin!!", HttpStatus.NOT_FOUND);
            }

            //Pin matching check
            String acc_no = (String) data.get("account_number");
            String pin_entered = (String) data.get("pin_number");
            Double amount_entered = (Double) data.get("amount");

            if (passwordEncoder.matches(pin_entered,check2.getPin_number())){

                //Available Enough balance
                AccBalance check3 = cashService.getAccount((String) data.get("account_number"));

                if(check3 != null && check3.getBalance() >= amount_entered){
                    accBalance = new AccBalance(acc_no, check3.getBalance()-amount_entered);
                    return new ResponseEntity<>("Amount debited \nAvailable Balance : " + cashService.cashTaken(accBalance).getBalance(),HttpStatus.OK);
                }

                return new ResponseEntity<>("No enough balance , Current Balance : "+ check3.getBalance() , HttpStatus.ACCEPTED);

            }
            else{
                return new ResponseEntity<>("Wrong pin number!!!",HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Not able to widthdraw " + e , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("api/atm/balance")
    public ResponseEntity<?> balanceCheck(@RequestBody Map<String,Object> data , Authentication authentication){
        try{

            String entered_acc = (String)data.get("account_number");
            String token_acc = authentication.getName();

            if(!entered_acc.equals(token_acc)){
                return new ResponseEntity<>("Access Denied , you can only " +
                        "access your account!!!"+
                        "Your account number : "+token_acc,HttpStatus.BAD_REQUEST);
            }

            AccHolder check1 = accountCreationService.findAccount(entered_acc);
            if (check1 == null) {
                return new ResponseEntity<>("Account not exists, So first create a account!!", HttpStatus.NOT_FOUND);
            }

            AccPin check2 = pinGenerationService.findPin((String) data.get("account_number"));

            if (check2 == null) {
                return new ResponseEntity<>("Pin is not generated for this account number, So generate pin!!", HttpStatus.NOT_FOUND);
            }

            String pin = (String) data.get("pin_number");
            if(!passwordEncoder.matches(pin,check2.getPin_number())){
                return new ResponseEntity<>("Pin is wrong!!",HttpStatus.BAD_REQUEST);
            }

            String acc_no = "********" + (String) ((String) data.get("account_number")).substring(8);

            return new ResponseEntity<>("Available Balance for account - " + acc_no+" : "+ cashService.getAccountBalance((String) data.get("account_number")),HttpStatus.ACCEPTED);

        }
        catch (Exception e){
            return new ResponseEntity<>("Not able to view balance at the moment " + e , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }




}
