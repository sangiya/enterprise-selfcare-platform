package com.sangiya.selfcare.account;

import jakarta.validation.constraints.NotBlank;

public class AccountUpdateRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String billingAddress;

    @NotBlank
    private String phoneNumber;

    public AccountUpdateRequest() {}

    public AccountUpdateRequest(String fullName, String billingAddress, String phoneNumber) {
        this.fullName = fullName;
        this.billingAddress = billingAddress;
        this.phoneNumber = phoneNumber;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getBillingAddress() { return billingAddress; }
    public void setBillingAddress(String billingAddress) { this.billingAddress = billingAddress; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
