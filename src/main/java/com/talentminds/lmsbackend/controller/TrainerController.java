package com.talentminds.lmsbackend.controller;

import com.talentminds.lmsbackend.dto.TrainerLoginRequestByEmailAndPassword;
import com.talentminds.lmsbackend.dto.TrainerLoginRequestByPhoneAndPassword;
import com.talentminds.lmsbackend.dto.TrainerRegisterRequest;
import com.talentminds.lmsbackend.model.Trainer;
import com.talentminds.lmsbackend.service.TrainerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/trainer")
public class TrainerController {
    private final Logger logger= LoggerFactory.getLogger(TrainerController.class);
    private final TrainerService trainerService;


    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;

    }




    @PostMapping("/register")
    ResponseEntity<Trainer>  registerTrainer(@RequestBody TrainerRegisterRequest trainerRegisterRequest){
        logger.info("Received request to register Trainer : {} ", trainerRegisterRequest.getEmail());
        Trainer registerdTrainer = trainerService.registerTrainer(trainerRegisterRequest);
        logger.info("Trainer registration successFull for :{} ", trainerRegisterRequest.getEmail());
        return  new ResponseEntity<>(registerdTrainer, HttpStatus.CREATED);
    }
    @PostMapping("/loginByEmailAndPassword")
    ResponseEntity<Trainer> loginByEmailAndPassword(@RequestBody TrainerLoginRequestByEmailAndPassword trainerLoginRequestByEmailAndPassword){
        logger.info("Received request to login Trainer :{} ", trainerLoginRequestByEmailAndPassword.getEmail());
        Trainer trainer = trainerService.loginByEmailAndPassword(trainerLoginRequestByEmailAndPassword);
        logger.info("Trainer login successfully for :{} ",trainerLoginRequestByEmailAndPassword.getEmail());
        return new ResponseEntity<>(trainer,HttpStatus.CREATED);
    }
    @PostMapping("/loginByPhoneAndPassword")
    ResponseEntity<Trainer> loginByPhoneAndPassword(@RequestBody TrainerLoginRequestByPhoneAndPassword trainerLoginRequestByPhoneAndPassword){
        logger.info("Recived Request to login Tainer :{} ",trainerLoginRequestByPhoneAndPassword.getPhone());
        Trainer trainer = trainerService.loginByPhoneAndPassword(trainerLoginRequestByPhoneAndPassword);
        logger.info("Trainer login successfully for :{} ",trainerLoginRequestByPhoneAndPassword.getPhone());
        return new ResponseEntity<>(trainer,HttpStatus.CREATED);
    }
}
