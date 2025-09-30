package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.*;
import com.talentminds.lmsbackend.exception.DuplicateResourseException;
import com.talentminds.lmsbackend.exception.EmailNotFoundException;
import com.talentminds.lmsbackend.exception.PhoneNotFoundException;
import com.talentminds.lmsbackend.model.Learner;
import com.talentminds.lmsbackend.repository.LearnerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearnerServiceImpl implements LearnerService{
    private final Logger logger= LoggerFactory.getLogger(LearnerServiceImpl.class);
    private final LearnerRepository learnerRepository;
    private final PasswordEncoder passwordEncoder;

    public LearnerServiceImpl(LearnerRepository learnerRepository,PasswordEncoder passwordEncoder) {
        this.learnerRepository = learnerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Learner addLeaner(LearnerRegistrationDto learnerRegistrationDto) {
        logger.info("Attempting to Register Leaner with email : {} ", learnerRegistrationDto.getEmail());
        if (learnerRepository.existsByEmail(learnerRegistrationDto.getEmail())) {
            logger.info("Learner with email {} already exists ", learnerRegistrationDto.getEmail());
            throw new DuplicateResourseException("Leaner with Email already Exists");
        }
        Learner learner=new Learner();
        learner.setFirstName(learnerRegistrationDto.getFirstName());
        learner.setLastName(learnerRegistrationDto.getLastName());
        learner.setEmail(learnerRegistrationDto.getEmail());
        learner.setPhoneNumber(learnerRegistrationDto.getPhoneNumber());
        learner.setPassword(passwordEncoder.encode(learnerRegistrationDto.getPassword()));
        learner.setDateOfBirth(learnerRegistrationDto.getDateOfBirth());
        learner.setGender(learnerRegistrationDto.getGender());
        learner.setPreferredLearningMode(learnerRegistrationDto.getPreferredLearningMode());
        learner.setSkills(learnerRegistrationDto.getSkills());
        Learner savedLearner = learnerRepository.save(learner);
        logger.info("learner registered with email :{} " ,savedLearner.getEmail());
        return savedLearner;
    }

    @Override
    public Learner loginByEmailAndPassword(LearnerEmailLoginDto learnerEmailLoginDto) {
        logger.info("Attempting to login with email :{} ", learnerEmailLoginDto.getEmail());
        Learner learner = learnerRepository.findByEmail(learnerEmailLoginDto.getEmail()).orElseThrow(() -> new EmailNotFoundException("Leaner with email " + learnerEmailLoginDto.getEmail() + " not found .Please Register to continue....."));
        if(!passwordEncoder.matches(learnerEmailLoginDto.getPassword(),learner.getPassword())){
            throw new RuntimeException("Invalid Password");
        }
        logger.info("Leaner Logged in successfully ,id={} ",learner.getLearnerId());
        return learner;
    }

    @Override
    public Learner loginByPhoneAndPassword(LearnerPhoneLoginDto learnerPhoneLoginDto) {
       logger.info("Attempting to login with Phone :{} ",learnerPhoneLoginDto.getPhone());
        Learner learner = learnerRepository.findByPhoneNumber(learnerPhoneLoginDto.getPhone()).orElseThrow(() -> new PhoneNotFoundException("Phonw with phone " + learnerPhoneLoginDto.getPhone() + " not found . Please Register using phone to continuee...."));
        if(!passwordEncoder.matches(learnerPhoneLoginDto.getPhone(),learner.getPassword())){
            throw new RuntimeException("Invalid Password");
        }
        logger.info("Learner logged in successfully , id={} ",learner.getLearnerId());
        return learner;
    }

    @Override
    public List<Learner> getAllLearners() {
        logger.info("Fetching all learners from repository");
        List<Learner> learners = learnerRepository.findAll();
        logger.info("Found {} learners in repository", learners.size());
        return learners;
    }


}
