package com.talentminds.lmsbackend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LearnerRegistrationDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String password;
    private LocalDate dateOfBirth;
    private String gender;
    private String preferredLearningMode;
    private String skills;
}
