package com.bankingApp.accountService.Service;

import com.bankingApp.accountService.dto.CreateAccountRequest;
import com.bankingApp.accountService.entity.Account;
import com.bankingApp.accountService.entity.BranchCode;
import com.bankingApp.accountService.entity.UserProfile;
import com.bankingApp.accountService.repository.AccountRepository;
import com.bankingApp.accountService.repository.BranchCodeRepository;
import com.bankingApp.accountService.repository.UserProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@Transactional
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    BranchCodeRepository branchCodeRepository;

    public void createAccount(CreateAccountRequest request) {

        Account account = new Account();


        BranchCode branchCode = branchCodeRepository.findByPostalCode(
                request.getAddress().getPostalCode()
        );

        if (branchCode == null) {
            throw new RuntimeException("Branch code not found for postal code: "
                    + request.getAddress().getPostalCode());
        }

        String branchCodeValue = branchCode.getBranchCode();
        String accountNumber = generateAccountNumber(branchCodeValue);
        account.setBranchCode(branchCode);

        account.setAccountNumber(accountNumber);
        account.setBalance(request.getAccountInfo().getInitialBalance());
        account.setCreatedAt(LocalDateTime.now());
        account.setUpdatedAt(LocalDateTime.now());

        UserProfile userProfile = new UserProfile();
        userProfile.setFirstName(request.getPersonalInfo().getFirstName());
        userProfile.setLastName(request.getPersonalInfo().getLastName());
        userProfile.setEmail(request.getPersonalInfo().getEmail());
        userProfile.setPhoneNumber(request.getPersonalInfo().getPhoneNumber());

        userProfile.setAddLine1(request.getAddress().getAddressLine1());
        userProfile.setAddLine2(request.getAddress().getAddressLine2());
        userProfile.setCity(request.getAddress().getCity());
        userProfile.setProvince(request.getAddress().getProvince());
        userProfile.setPostalCode(request.getAddress().getPostalCode());
        userProfile.setCountry(request.getAddress().getCountry());
        userProfile.setCreatedAt(LocalDateTime.now());
        userProfile.setUpdatedAt(LocalDateTime.now());

        userProfile.setAccount(account);
        account.setUserProfile(userProfile);

        accountRepository.save(account);
    }

    private String generateAccountNumber(String branchCode) {
        String accountNumber;
        int maxAttempts = 10;
        int attempts = 0;

        do {
            // Generate 7-digit random number
            String uniqueNumber = String.format("%07d",
                    new Random().nextInt(10000000));

            accountNumber = branchCode + uniqueNumber;
            attempts++;

            if (attempts >= maxAttempts) {
                throw new RuntimeException("Failed to generate unique account number");
            }

        } while (accountRepository.existsByAccountNumber(accountNumber));

        return accountNumber;
    }


}
