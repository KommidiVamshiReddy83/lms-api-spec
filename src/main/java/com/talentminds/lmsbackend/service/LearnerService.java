package com.talentminds.lmsbackend.service;

import com.talentminds.lmsbackend.dto.LearnerEmailLoginDto;
import com.talentminds.lmsbackend.dto.LearnerPhoneLoginDto;
import com.talentminds.lmsbackend.dto.LearnerRegistrationDto;
import com.talentminds.lmsbackend.model.Learner;

import java.util.List;

public interface LearnerService {
    Learner addLeaner(LearnerRegistrationDto learnerRegistrationDto);
    Learner loginByEmailAndPassword(LearnerEmailLoginDto learnerEmailLoginDto);
    Learner loginByPhoneAndPassword(LearnerPhoneLoginDto learnerPhoneLoginDto);



    List<Learner> getAllLearners();
}
