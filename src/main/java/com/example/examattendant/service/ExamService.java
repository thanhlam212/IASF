package com.example.examattendant.service;

import com.example.examattendant.model.Exam;

import java.util.List;
import java.util.Optional;

public interface ExamService {

    List<Exam> findAll();

    Optional<Exam> findById(Long id);

    Exam save(Exam exam);

    void deleteById(Long id);

    boolean existsByName(String name);
}
