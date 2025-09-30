package com.talentminds.lmsbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class TrainerLoginRequestByEmailAndPassword {
    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    private String password;

    public TrainerLoginRequestByEmailAndPassword(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public TrainerLoginRequestByEmailAndPassword() {
    }

    public @NotBlank(message = "email is required") @Email(message = "email must be valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "email is required") @Email(message = "email must be valid") String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
