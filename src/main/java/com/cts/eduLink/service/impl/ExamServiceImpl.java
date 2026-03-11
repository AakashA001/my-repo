package com.cts.eduLink.service.impl;

import com.cts.eduLink.application.entity.Exam;
import com.cts.eduLink.repository.ExamRepository;
import com.cts.eduLink.repository.CourseRepository;
import com.cts.eduLink.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    @Override
    public Exam getExam(Long id) {
        return examRepository.findById(id).orElse(null);
    }

    @Override
    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }

    @Override
    public Exam createExam(Exam exam, Long courseId) {
        exam.setCourse(courseRepository.findById(courseId).orElse(null));
        return examRepository.save(exam);
    }

    @Override
    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }
}