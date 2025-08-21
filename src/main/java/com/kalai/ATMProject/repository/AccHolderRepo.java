package com.kalai.ATMProject.repository;

import com.kalai.ATMProject.model.AccHolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface AccHolderRepo extends JpaRepository<AccHolder, String> {
}
