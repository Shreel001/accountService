package com.bankingApp.accountService.controller;

import com.bankingApp.accountService.Service.AccountService;
import com.bankingApp.accountService.Utility.UniqueNumber;
import com.bankingApp.accountService.dto.CreateAccountRequest;
import com.bankingApp.accountService.entity.Account;
import com.bankingApp.accountService.repository.AccountRepository;
import com.bankingApp.accountService.repository.BranchCodeRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Data
@RestController
@RequestMapping()
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/create-account")
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest createAccountRequest){

        try{
            accountService.createAccount(createAccountRequest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(accountService);
    }


}
