package com.bankingApp.accountService.repository;

import com.bankingApp.accountService.entity.BranchCode;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BranchCodeRepository extends JpaRepository<BranchCode, String> {

    BranchCode findByPostalCode(String postalCode);

}
