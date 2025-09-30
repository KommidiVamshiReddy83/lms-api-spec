package com.talentminds.lmsbackend.controller;

import com.talentminds.lmsbackend.dto.CourseDTO;
import com.talentminds.lmsbackend.dto.LearnerEmailLoginDto;
import com.talentminds.lmsbackend.dto.LearnerPhoneLoginDto;
import com.talentminds.lmsbackend.dto.LearnerRegistrationDto;
import com.talentminds.lmsbackend.model.Course;
import com.talentminds.lmsbackend.model.Learner;
import com.talentminds.lmsbackend.service.LearnerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/learner")
public class LearnerController {
    private final Logger logger= LoggerFactory.getLogger(LearnerController.class);
    private final LearnerService learnerService;

    public LearnerController(LearnerService learnerService) {
        this.learnerService = learnerService;
    }
    @PostMapping("/addLearner")
    ResponseEntity<Learner> addleaner(@RequestBody LearnerRegistrationDto learnerRegistrationDto){
        logger.info("API request recived to add Learner :{} ",learnerRegistrationDto.getFirstName());
        Learner learnerAdded = learnerService.addLeaner(learnerRegistrationDto);
        logger.info("Learner Added with  name and ID "+ learnerRegistrationDto.getFirstName(), learnerAdded.getLearnerId());
        return new ResponseEntity<>(learnerAdded,HttpStatus.CREATED);
    }
    @PostMapping ("/loginByEmailAndPassword")
    ResponseEntity<Learner> loginByEmailAndPassword (@RequestBody LearnerEmailLoginDto learnerEmailLoginDto){
        logger.info("API request recived to Login  Learner :{} ",learnerEmailLoginDto.getEmail());
        Learner learner = learnerService.loginByEmailAndPassword((learnerEmailLoginDto));
        logger.info("Learner LoggedIn with  name and ID "+ learner.getFirstName(), learner.getLearnerId());
        return new ResponseEntity<>(learner,HttpStatus.CREATED);

    }
    @PostMapping("/loginByPhoneAndPassword")
    ResponseEntity<Learner> loginByPhoneAndPassword(@RequestBody LearnerPhoneLoginDto learnerPhoneLoginDto){
        logger.info("API request recived to Login Learner :{} ",learnerPhoneLoginDto.getPhone());
        Learner learner = learnerService.loginByPhoneAndPassword(learnerPhoneLoginDto);
        logger.info("Learner LoggedIn with  name and ID "+ learner.getFirstName(), learner.getLearnerId());
        return new ResponseEntity<>(learner,HttpStatus.CREATED);
    }
    @GetMapping("/getAllLearners")
    public ResponseEntity<List<Learner>> getAllLearners() {
        logger.info("API request received to get all learners");

        List<Learner> allLearners = learnerService.getAllLearners();

        logger.info("Fetched {} learners from the database", allLearners.size());
        return new ResponseEntity<>(allLearners, HttpStatus.OK);
    }

}
