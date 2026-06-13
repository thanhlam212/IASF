package com.example.examattendant.repository;

import com.example.examattendant.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

    /**
     * Tìm exam theo tên (dùng để check unique name khi tạo mới)
     */
    Optional<Exam> findByName(String name);

    /**
     * Kiểm tra exam có tên tương ứng tồn tại không
     */
    boolean existsByName(String name);
}
