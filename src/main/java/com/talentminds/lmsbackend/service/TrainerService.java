package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.TrainerLoginRequestByEmailAndPassword;
import com.talentminds.lmsbackend.dto.TrainerLoginRequestByPhoneAndPassword;
import com.talentminds.lmsbackend.dto.TrainerRegisterRequest;
import com.talentminds.lmsbackend.model.Trainer;

public interface TrainerService {
    Trainer registerTrainer(TrainerRegisterRequest trainerRegisterRequest);
    Trainer loginByEmailAndPassword(TrainerLoginRequestByEmailAndPassword trainerLoginRequestByEmailAndPassword);
    Trainer loginByPhoneAndPassword(TrainerLoginRequestByPhoneAndPassword trainerLoginRequestByPhoneAndPassword);
}
