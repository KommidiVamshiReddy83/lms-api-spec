package com.talentminds.lmsbackend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CourseDTO {
    @NotBlank(message = "course Name is Required")
    private String courseName;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Category is required")
    private String category;

    @Min(value = 1, message = "Duration must be at least 1 hour")
    private int durationInHours;

    @Min(value = 0, message = "Course price must be non-negative")
    private double coursePrice;

    @NotBlank(message = "Language is required")
    private String language;

    @NotNull(message = "Trainer ID is required")
    private Long trainerId;

    public @NotBlank(message = "course Name is Required") String getCourseName() {
        return courseName;
    }

    public void setCourseName(@NotBlank(message = "course Name is Required") String courseName) {
        this.courseName = courseName;
    }

    public @NotBlank(message = "Description is required") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank(message = "Description is required") String description) {
        this.description = description;
    }

    public @NotBlank(message = "Category is required") String getCategory() {
        return category;
    }

    public void setCategory(@NotBlank(message = "Category is required") String category) {
        this.category = category;
    }

    public @Min(value = 1, message = "Duration must be at least 1 hour") int getDurationInHours() {
        return durationInHours;
    }

    public void setDurationInHours(@Min(value = 1, message = "Duration must be at least 1 hour") int durationInHours) {
        this.durationInHours = durationInHours;
    }

    public @Min(value = 0, message = "Course price must be non-negative") double getCoursePrice() {
        return coursePrice;
    }

    public void setCoursePrice(@Min(value = 0, message = "Course price must be non-negative") double coursePrice) {
        this.coursePrice = coursePrice;
    }

    public @NotBlank(message = "Language is required") String getLanguage() {
        return language;
    }

    public void setLanguage(@NotBlank(message = "Language is required") String language) {
        this.language = language;
    }

    public @NotNull(message = "Trainer ID is required") Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(@NotNull(message = "Trainer ID is required") Long trainerId) {
        this.trainerId = trainerId;
    }
}
