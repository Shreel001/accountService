package com.bankingApp.accountService.dto;


import jakarta.validation.Valid;

public class CreateAccountRequest {
    @Valid
    private AccountInfo accountInfo;

    @Valid
    private PersonalInfo personalInfo;

    @Valid
    private Address address;

    public @Valid AccountInfo getAccountInfo() {
        return accountInfo;
    }

    public void setAccountInfo(@Valid AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public @Valid PersonalInfo getPersonalInfo() {
        return personalInfo;
    }

    public void setPersonalInfo(@Valid PersonalInfo personalInfo) {
        this.personalInfo = personalInfo;
    }

    public @Valid Address getAddress() {
        return address;
    }

    public void setAddress(@Valid Address address) {
        this.address = address;
    }
}
