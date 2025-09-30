package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.TrainerLoginRequestByEmailAndPassword;
import com.talentminds.lmsbackend.dto.TrainerLoginRequestByPhoneAndPassword;
import com.talentminds.lmsbackend.dto.TrainerRegisterRequest;
import com.talentminds.lmsbackend.exception.DuplicateResourseException;
import com.talentminds.lmsbackend.exception.EmailNotFoundException;
import com.talentminds.lmsbackend.exception.PhoneNotFoundException;
import com.talentminds.lmsbackend.model.Trainer;
import com.talentminds.lmsbackend.repository.TrainerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TrainerServiceImpl implements TrainerService{
    private static final Logger logger= LoggerFactory.getLogger(TrainerServiceImpl.class);
    private final PasswordEncoder passwordEncoder;
private final TrainerRepository trainerRepository;

    public TrainerServiceImpl(PasswordEncoder passwordEncoder, TrainerRepository trainerRepository) {
        this.passwordEncoder = passwordEncoder;
        this.trainerRepository = trainerRepository;
    }

    @Override
    public Trainer registerTrainer(TrainerRegisterRequest trainerRegisterRequest) {
        logger.info("Attempting to register trainer with email : {} ", trainerRegisterRequest.getEmail());
        if(trainerRepository.existsByemail(trainerRegisterRequest.getEmail())){
            logger.warn("trainer with email {} already exists ", trainerRegisterRequest.getEmail());
            throw new DuplicateResourseException("Trainer with email already exists ");
        }
        Trainer trainer=new Trainer();
        trainer.setFirstName(trainerRegisterRequest.getFirstName());
        trainer.setLastName(trainerRegisterRequest.getLastName());
        trainer.setEmail(trainerRegisterRequest.getEmail());
        trainer.setPhone(trainerRegisterRequest.getPhone());
        trainer.setExpertiseIn(trainerRegisterRequest.getExpertiseIn());
        trainer.setQualification(trainerRegisterRequest.getQualification());
        trainer.setExperience(trainerRegisterRequest.getExperience());
        trainer.setPassword(passwordEncoder.encode(trainerRegisterRequest.getPassword()));
        Trainer saveedTrainer = trainerRepository.save(trainer);
        logger.info("Trainer registered,id={} ",saveedTrainer.getTrainerId());
        return saveedTrainer;

    }

    @Override
    public Trainer loginByEmailAndPassword(TrainerLoginRequestByEmailAndPassword trainerLoginRequestByEmailAndPassword) {
        logger.info("Attempting to Login with email : {} ",trainerLoginRequestByEmailAndPassword.getEmail());
        Trainer trainer = trainerRepository.findByEmail(trainerLoginRequestByEmailAndPassword.getEmail()).orElseThrow(()->new EmailNotFoundException("Trainer with email "+ trainerLoginRequestByEmailAndPassword.getEmail()+" not found please register to login."));
       if(!passwordEncoder.matches(trainerLoginRequestByEmailAndPassword.getPassword(),trainer.getPassword())){
           throw new RuntimeException("Invalid Password");
       }

        logger.info("Trainer logged in successfully ,id={}",trainer.getTrainerId());
        return trainer;

    }

    @Override
    public Trainer loginByPhoneAndPassword(TrainerLoginRequestByPhoneAndPassword trainerLoginRequestByPhoneAndPassword) {
       logger.info("Attempting to Login with Phone :{} ",trainerLoginRequestByPhoneAndPassword.getPhone());
        Trainer trainer = trainerRepository.findByPhone(trainerLoginRequestByPhoneAndPassword.getPhone()).orElseThrow(() -> new PhoneNotFoundException("Trainer with phone " + trainerLoginRequestByPhoneAndPassword + " not found "));
       if(!passwordEncoder.matches(trainerLoginRequestByPhoneAndPassword.getPhone(),trainer.getPassword())){
           throw new RuntimeException("Invalid Password");
       }
        logger.info("Trainer logged in successfully ,id={}",trainer.getTrainerId());
        return trainer;


    }
}
