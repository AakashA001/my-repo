package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.Exam;
import java.util.List;

public interface ExamService {
    List<Exam> getAllExams();
    Exam getExam(Long id);
    Exam saveExam(Exam exam);
    Exam createExam(Exam exam, Long courseId);
    void deleteExam(Long id);
}