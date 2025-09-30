
//🎯 Learner Entity – Suggested Input Fields
//1. Basic Details (for registration & login)
//
//learnerId (Primary Key – auto-generated, Long/UUID)
//
//firstName (String)
//
//lastName (String)
//
//email (String, unique – used for login)
//
//phoneNumber (String, optional but good to have)
//
//password (String – hashed & salted, not plain text)
//
//2. Profile Information
//
//dateOfBirth (LocalDate, optional)
//
//gender (Enum/String: MALE, FEMALE, OTHER)
//
//address (String or embed object with street, city, state, country, zip)
//
//profilePictureUrl (String – store path/URL)
//
//3. Learning-Related Information
//
//educationLevel (String/Enum: High School, Bachelor’s, Master’s, etc.)
//
//preferredLearningMode (Enum/String: Online, Offline, Hybrid)
//
//skills (List<String>) – Ex: Java, SQL, React
//
//interests (List<String>) – Ex: Data Science, Cloud, Cybersecurity
//
//4. System Related Fields
//
//registrationDate (LocalDateTime – auto filled)
//
//lastLogin (LocalDateTime)
//
//status (Enum: ACTIVE, INACTIVE, BLOCKED)
//
//roles (Set<Role> – e.g., ROLE_LEARNER, ROLE_ADMIN for security/JWT)

package com.talentminds.lmsbackend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
public class Learner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long learnerId;

    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String password;

    private LocalDate dateOfBirth;
    private String gender;
    private String preferredLearningMode;
    private String skills;

    public Long getLearnerId() {
        return learnerId;
    }

    public void setLearnerId(Long learnerId) {
        this.learnerId = learnerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPreferredLearningMode() {
        return preferredLearningMode;
    }

    public void setPreferredLearningMode(String preferredLearningMode) {
        this.preferredLearningMode = preferredLearningMode;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }
}

