package com.bankingApp.accountService;

import com.bankingApp.accountService.entity.BranchCode;
import com.bankingApp.accountService.repository.BranchCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AccountServiceApplication implements CommandLineRunner {

	// Inject the repository as a field (Spring handles this)
	@Autowired
	BranchCodeRepository branchCodeRepository;

	public static void main(String[] args) {
		// This is the standard entry point. Do NOT use the repository here.
		SpringApplication.run(AccountServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		BranchCode branchcode = branchCodeRepository.findByPostalCode("L6H");

		if (branchcode != null) {
			System.out.println("Branch Code found at startup: " + branchcode.getBranchCode());
		} else {
			System.out.println("Branch Code A0A not found.");
		}
	}
}
