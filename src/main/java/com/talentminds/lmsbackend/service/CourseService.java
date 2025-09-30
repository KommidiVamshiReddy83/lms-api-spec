package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.CourseDTO;
import com.talentminds.lmsbackend.model.Course;

import java.util.List;

public interface CourseService {
    Course addCourse(CourseDTO courseDTO);
    List<Course> getCourseByTrainerId(Long trainerId);
}
