package com.talentminds.lmsbackend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Entity
@Table(name="trainers",uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trainerId;

    @Column(nullable = false)

    private String firstName;
    private String lastName;
    @Column(nullable = false,unique = true)


    private String email;
    @Column(nullable = false,unique = true)

    private String phone;
    @Column(nullable = false)
    @JsonIgnore
    private String password;

    private String expertiseIn;
    private String qualification;
    private String experience;
  @OneToMany(mappedBy = "trainer" ,cascade = CascadeType.ALL,orphanRemoval = true)
  @JsonIgnore
  private List<Course> course;

    public Trainer() {
    }

    public List<Course> getCourse() {
        return course;
    }

    public void setCourse(List<Course> course) {
        this.course = course;
    }

    public Trainer(Long trainerId, String firstName, String lastName, String email, String phone, String expertiseIn, String qualification, String experience) {
        this.trainerId = trainerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.expertiseIn = expertiseIn;
        this.qualification = qualification;
        this.experience = experience;
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getExpertiseIn() {
        return expertiseIn;
    }

    public void setExpertiseIn(String expertiseIn) {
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

    @Override
    public String toString() {
        return "Trainer{" +
                "trainerId=" + trainerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", password='" + password + '\'' +
                ", expertiseIn='" + expertiseIn + '\'' +
                ", qualification='" + qualification + '\'' +
                ", experience='" + experience + '\'' +
                '}';
    }
}
