package com.kalai.ATMProject.repository;

import com.kalai.ATMProject.model.AccBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccBalanceRepo extends JpaRepository<AccBalance , String> {
}
