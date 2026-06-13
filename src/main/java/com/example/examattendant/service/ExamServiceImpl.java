package com.example.examattendant.service;

import com.example.examattendant.model.Exam;
import com.example.examattendant.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Override
    public List<Exam> findAll() {
        return examRepository.findAll();
    }

    @Override
    public Optional<Exam> findById(Long id) {
        return examRepository.findById(id);
    }

    @Override
    public Exam save(Exam exam) {
        LocalDateTime now = LocalDateTime.now();
        // Nếu là tạo mới (chưa có ID) → set createdAt
        if (exam.getId() == null) {
            exam.setCreatedAt(now);
        }
        // Luôn set updatedAt
        exam.setUpdatedAt(now);
        return examRepository.save(exam);
    }

    @Override
    public void deleteById(Long id) {
        examRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return examRepository.existsByName(name);
    }
}
