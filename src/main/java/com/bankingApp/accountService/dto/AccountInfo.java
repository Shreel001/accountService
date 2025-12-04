package com.bankingApp.accountService.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

public class AccountInfo {

    @NotBlank
    private String accountType;

    @NotBlank
    private String accountNumber;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal initialBalance;

    public @NotBlank String getAccountType() {
        return accountType;
    }

    public void setAccountType(@NotBlank String accountType) {
        this.accountType = accountType;
    }

    public @NotBlank String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(@NotBlank String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public @NotNull @DecimalMin("0.0") BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(@NotNull @DecimalMin("0.0") BigDecimal initialBalance) {
        this.initialBalance = initialBalance;
    }
}
