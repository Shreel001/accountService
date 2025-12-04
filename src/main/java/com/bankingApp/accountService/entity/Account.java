package com.bankingApp.accountService.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.UniqueElements;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "account_detail")
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(name = "user_id")
    private Long userId;

    @NotBlank(message = "account is required")
    @UniqueElements
    @Column(name = "account_number")
    private String accountNumber;

    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL)
    private UserProfile userProfile;

    @Column(name = "balance", nullable = false)
    private BigDecimal balance;

    @ManyToOne
    @JoinColumn(name = "home_branch", referencedColumnName = "branch_code", nullable = false)
    private BranchCode branchCode;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public @NotBlank Long getUserId() {
        return userId;
    }

    public void setUserId(@NotBlank Long userId) {
        this.userId = userId;
    }

    public @NotBlank(message = "account is required") @UniqueElements String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(@NotBlank(message = "account is required") @UniqueElements String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfile userProfile) {
        this.userProfile = userProfile;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public BranchCode getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(BranchCode branchCode) {
        this.branchCode = branchCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
