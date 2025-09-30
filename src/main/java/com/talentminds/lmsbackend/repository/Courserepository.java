package com.talentminds.lmsbackend.repository;

import com.talentminds.lmsbackend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Courserepository extends JpaRepository<Course,Long> {
    boolean existsBycourseName(String courseName);
    List<Course> findByTrainer_TrainerId(Long trainerId);

}
