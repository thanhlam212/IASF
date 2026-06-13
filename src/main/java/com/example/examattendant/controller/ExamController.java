package com.example.examattendant.controller;

import com.example.examattendant.model.Exam;
import com.example.examattendant.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class ExamController {

    @Autowired
    private ExamService examService;

    // ============================================================
    // [2p] HOME PAGE
    // ============================================================
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // ============================================================
    // [2.5p] ALL EXAMS PAGE - Hiển thị danh sách tất cả exams
    // ============================================================
    @GetMapping("/exams")
    public String listExams(Model model) {
        model.addAttribute("exams", examService.findAll());
        return "exam-list";
    }

    // ============================================================
    // [2.5p] VIEW EXAM DETAIL
    // Hiển thị: id, name, duration, description, created_at, updated_at
    // Timestamps format: dd-MM-yyyy hh:mm:ss
    // ============================================================
    @GetMapping("/exams/{id}")
    public String viewExamDetail(@PathVariable Long id, Model model) {
        Optional<Exam> exam = examService.findById(id);
        if (exam.isEmpty()) {
            return "redirect:/exams";
        }
        model.addAttribute("exam", exam.get());
        return "exam-detail";
    }

    // ============================================================
    // [3p] DELETE EXAM
    // Xóa exam theo id, redirect về danh sách sau khi xóa
    // ============================================================
    @GetMapping("/exams/delete/{id}")
    public String deleteExam(@PathVariable Long id) {
        examService.deleteById(id);
        return "redirect:/exams";
    }

    // ============================================================
    // SHOW NEW EXAM FORM
    // ============================================================
    @GetMapping("/exams/new")
    public String showNewExamForm(Model model) {
        model.addAttribute("exam", new Exam());
        return "exam-form";
    }

    // ============================================================
    // [7p] SUBMIT NEW EXAM
    // - [3p] Validate required fields: name, description
    // - [1p] Validate duration: required + positive number
    // - Unique name check
    // - Auto-generate ID (handled by DB)
    // - Auto-set created_at và updated_at = current timestamp
    // - [0.5p] Cancel → redirect /exams
    // - Giữ nguyên input khi có lỗi
    // ============================================================
    @PostMapping("/exams/new")
    public String createExam(@Valid @ModelAttribute("exam") Exam exam,
                             BindingResult result) {

        // Kiểm tra unique name (chỉ check khi field name không có lỗi blank)
        if (exam.getName() != null && !exam.getName().isBlank()) {
            if (examService.existsByName(exam.getName().trim())) {
                result.rejectValue("name", "error.exam.name.duplicate",
                        "Exam name already exists. Please choose a different name.");
            }
        }

        // Nếu có lỗi validation → trả lại form, giữ nguyên input người dùng đã nhập
        if (result.hasErrors()) {
            return "exam-form";
        }

        // Trim tên trước khi lưu
        exam.setName(exam.getName().trim());

        // Lưu vào DB (createdAt + updatedAt tự set trong service)
        examService.save(exam);

        return "redirect:/exams";
    }
}
