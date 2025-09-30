package com.talentminds.lmsbackend.controller;

import com.talentminds.lmsbackend.dto.CourseDTO;
import com.talentminds.lmsbackend.dto.CourseResponseDTO;
import com.talentminds.lmsbackend.model.Course;
import com.talentminds.lmsbackend.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    Logger logger= LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;


    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/addcourse")
    ResponseEntity<CourseResponseDTO> addcourse(@RequestBody CourseDTO courseDTO){
        logger.info("API request received to add course: {}", courseDTO.getCourseName());
        Course courseAdded = courseService.addCourse(courseDTO);
        logger.info("Course added  with name and Trainer Id "+ courseDTO.getCourseName(),courseDTO.getTrainerId());
        CourseResponseDTO responseDTO = new CourseResponseDTO(
                courseAdded.getCourseId(),
                courseAdded.getCourseName(),
                courseAdded.getDescription(),
                courseAdded.getCategory(),
                courseAdded.getDurationInHours(),
                courseAdded.getCoursePrice(),
                courseAdded.getLanguage(),
                courseAdded.getTrainer().getTrainerId(), courseAdded.getTrainer().getFirstName() + " " + courseAdded.getTrainer().getLastName()
        );
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/getCourseByTrainerId/{trainerId}")

    ResponseEntity<List<Course>> getCourseByTrainerId( @PathVariable Long trainerId){
        logger.info("API request received to fetch courses for trainerId: {}", trainerId);
        List<Course> courseByTrainerId = courseService.getCourseByTrainerId(trainerId);
        return new ResponseEntity<>(courseByTrainerId,HttpStatus.CREATED);
    }


}
