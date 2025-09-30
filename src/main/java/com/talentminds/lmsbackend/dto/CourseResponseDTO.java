package com.talentminds.lmsbackend.dto;

public class CourseResponseDTO {
    private Long courseId;
    private String courseName;
    private String description;
    private String category;
    private int durationInHours;
    private double coursePrice;
    private String language;
    private Long trainerId;
    private String trainerName; // Optional: if you want to include trainer name

    // Constructors
    public CourseResponseDTO() {}

    public CourseResponseDTO(Long courseId, String courseName, String description, String category,
                             int durationInHours, double coursePrice, String language,
                             Long trainerId, String trainerName) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.category = category;
        this.durationInHours = durationInHours;
        this.coursePrice = coursePrice;
        this.language = language;
        this.trainerId = trainerId;
        this.trainerName = trainerName;
    }

    // Getters & Setters
    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getDurationInHours() {
        return durationInHours;
    }

    public void setDurationInHours(int durationInHours) {
        this.durationInHours = durationInHours;
    }

    public double getCoursePrice() {
        return coursePrice;
    }

    public void setCoursePrice(double coursePrice) {
        this.coursePrice = coursePrice;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }
}
