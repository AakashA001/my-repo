package com.cts.eduLink.controller;

import com.cts.eduLink.application.entity.Exam;
import com.cts.eduLink.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam")
public class ExamController {

    @Autowired
    private ExamService examService;

    @GetMapping
    public List<Exam> getAllExams() {
        return examService.getAllExams();
    }

    @GetMapping("/{id}")
    public Exam getExamById(@PathVariable Long id) {
        return examService.getExam(id);
    }

    @PostMapping
    public Exam createExam(@RequestBody Exam exam, @RequestParam("course_id") Long courseId) {
        return examService.createExam(exam, courseId);
    }

    @PutMapping
    public Exam updateExam(@RequestBody Exam exam) {
        return examService.saveExam(exam);
    }

    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable Long id) {
        examService.deleteExam(id);
    }
}