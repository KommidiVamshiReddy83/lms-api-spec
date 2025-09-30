package com.talentminds.lmsbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class TrainerRegisterRequest {


    @NotBlank(message = "First Name is Required")
    private String firstName;
    private String lastName;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;
    @NotBlank(message = "password must be atleast length of 6 ")
    private String password;

    @Pattern(regexp = "^[0-9]{10,15}$",message = "phone must be 10-15 digits")
    private String phone;
    @NotBlank(message = "expertiseIn is required")
    private String expertiseIn;
    private String qualification;
    private String experience;

    public TrainerRegisterRequest() {
    }

    public TrainerRegisterRequest(String firstName, String lastName, String email, String phone, String expertiseIn, String qualification, String experience) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.expertiseIn = expertiseIn;
        this.qualification = qualification;
        this.experience = experience;
    }



    public @NotBlank(message = "First Name is Required") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank(message = "First Name is Required") String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public @NotBlank(message = "email is required") @Email(message = "email must be valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "email is required") @Email(message = "email must be valid") String email) {
        this.email = email;
    }

    public @Pattern(regexp = "^[0-9]{10,15}$", message = "phone must be 10-15 digits") String getPhone() {
        return phone;
    }

    public void setPhone(@Pattern(regexp = "^[0-9]{10,15}$", message = "phone must be 10-15 digits") String phone) {
        this.phone = phone;
    }

    public @NotBlank(message = "expertiseIn is required") String getExpertiseIn() {
        return expertiseIn;
    }

    public void setExpertiseIn(@NotBlank(message = "expertiseIn is required") String expertiseIn) {
        this.expertiseIn = expertiseIn;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public @NotBlank(message = "password must be atleast length of 6 ") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "password must be atleast length of 6 ") String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "TrainerRegisterRequest{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", expertiseIn='" + expertiseIn + '\'' +
                ", qualification='" + qualification + '\'' +
                ", experience='" + experience + '\'' +
                '}';
    }
}
