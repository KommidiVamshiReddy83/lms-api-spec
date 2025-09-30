package com.talentminds.lmsbackend.repository;

import com.talentminds.lmsbackend.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface TrainerRepository extends JpaRepository<Trainer,Long> {
boolean existsByemail(String email);
boolean existsByphone(String phone);
Optional<Trainer> findByEmail(String email);
Optional<Trainer> findByPhone(String  phone);
}
