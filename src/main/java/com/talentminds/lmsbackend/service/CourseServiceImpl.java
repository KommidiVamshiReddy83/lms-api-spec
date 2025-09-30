package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.CourseDTO;
import com.talentminds.lmsbackend.model.Course;
import com.talentminds.lmsbackend.model.Trainer;
import com.talentminds.lmsbackend.repository.Courserepository;
import com.talentminds.lmsbackend.repository.TrainerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
     private  final Logger logger= LoggerFactory.getLogger(CourseServiceImpl.class);
    private  final Courserepository courserepository;
    private final TrainerRepository trainerRepository;

    public CourseServiceImpl(Courserepository courserepository, TrainerRepository trainerRepository) {
        this.courserepository = courserepository;
        this.trainerRepository = trainerRepository;
    }

    @Override
    public Course addCourse(CourseDTO courseDTO) {
        logger.info("Request Received to add the course "+ courseDTO.getCourseName());
         boolean exists=courserepository.existsBycourseName(courseDTO.getCourseName());
         if(exists){
             throw  new RuntimeException("Course already exists with same name");

         }
         Trainer trainer=trainerRepository.findById(courseDTO.getTrainerId()).orElseThrow(()->new RuntimeException("Trainer not found with Id "+ courseDTO.getTrainerId()));

       Course course=new Course();
        course.setCourseName(courseDTO.getCourseName());
        course.setDescription(courseDTO.getDescription());
        course.setCategory(courseDTO.getCategory());
        course.setDurationInHours(courseDTO.getDurationInHours());
        course.setCoursePrice(courseDTO.getCoursePrice());
        course.setLanguage(courseDTO.getLanguage());
        course.setTrainer(trainer);
       return courserepository.save(course);


    }

    @Override
    public List<Course> getCourseByTrainerId(Long trainerId) {

       return (List<Course>) courserepository.findByTrainer_TrainerId(trainerId);
    }


}
