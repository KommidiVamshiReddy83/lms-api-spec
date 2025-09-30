package com.talentminds.lmsbackend.dto;

import jakarta.validation.constraints.Pattern;

public class TrainerLoginRequestByPhoneAndPassword {
    @Pattern(regexp = "^[0-9]{10,15}$",message = "phone must be 10-15 digits")
    private String phone;
    private String password;

    public TrainerLoginRequestByPhoneAndPassword(String phone, String password) {
        this.phone = phone;
        this.password = password;
    }

    public TrainerLoginRequestByPhoneAndPassword() {
    }

    public @Pattern(regexp = "^[0-9]{10,15}$", message = "phone must be 10-15 digits") String getPhone() {
        return phone;
    }

    public void setPhone(@Pattern(regexp = "^[0-9]{10,15}$", message = "phone must be 10-15 digits") String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
