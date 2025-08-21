package com.kalai.ATMProject.repository;

import com.kalai.ATMProject.model.AccPin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccPinRepo extends JpaRepository<AccPin , String> {
    AccPin findByAccountNumber(String account_number);

}
