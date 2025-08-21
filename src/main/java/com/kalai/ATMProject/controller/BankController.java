package com.kalai.ATMProject.controller;

import com.kalai.ATMProject.model.AccBalance;
import com.kalai.ATMProject.model.AccHolder;
import com.kalai.ATMProject.model.AccPin;
import com.kalai.ATMProject.service.AccountCreationService;
import com.kalai.ATMProject.service.CashService;
import com.kalai.ATMProject.service.PinGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class BankController {

    @Autowired
    private AccountCreationService accountCreationService;

    @Autowired
    private PinGenerationService pinGenerationService;

    @Autowired
    private CashService cashService;

    @PostMapping("/creation")
    public ResponseEntity<?> createAccount(@RequestBody AccHolder user){
        try {
            AccHolder check = accountCreationService.findAccount(user.getAccount_number());
            if(check != null){
                return new ResponseEntity<>("Account number already exists!!",HttpStatus.CONFLICT);
            }
            return new ResponseEntity<>("Account Created Successfully!!!\n" + accountCreationService.createAccount(user), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Account not created "+e , HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody AccPin user){
        try {
            String s = pinGenerationService.verify(user);
            return new ResponseEntity<>("Your web token : \n"+s, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>("No such Account exists" + e, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("api/atm/cash_deposit")
    public ResponseEntity<?> cashDeposit(@RequestBody AccBalance deposit , Authentication authentication){
        try {


            AccHolder check1 = accountCreationService.findAccount(deposit.getAccount_number());
            if (check1 == null) {
                return new ResponseEntity<>("Account not exists, So first create a account!!", HttpStatus.NOT_FOUND);
            }

            AccPin check2 = pinGenerationService.findPin(deposit.getAccount_number());

            if (check2 == null) {
                return new ResponseEntity<>("Pin is not generated for this account number, So generate pin!!", HttpStatus.NOT_FOUND);
            }

            return new ResponseEntity<>("Amount " + deposit.getBalance() + " is successfully credited!!\n" +
                    "Total Available Balance : " + cashService.cashDeposit(deposit).getBalance(),HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Cash not deposited "+ e ,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/getAccountDetails")
    public ResponseEntity<?> getAccountDetails(@RequestBody Map<String,Object> user,Authentication authentication){
        try{

            String entered_acc = (String)user.get("account_number");
            String token_acc = authentication.getName();

            if(!entered_acc.equals(token_acc)){
                return new ResponseEntity<>("Access Denied , you can only " +
                        "access your account!!!\n"+
                        "Your account number : "+token_acc,HttpStatus.BAD_REQUEST);
            }

            AccHolder check1 = accountCreationService.findAccount((String) user.get("account_number"));
            if (check1 == null) {
                return new ResponseEntity<>("Account not exists!!", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>("Account Holder Name : "+ check1.getAccount_holder_name()
                    +"\nAccount Number : ********"+ check1.getAccount_number().substring(8)
                    +"\nAccount Type : "+ check1.getAccount_type(),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Not found" + e , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
