package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.Grade;
import java.util.List;

public interface GradeService {
    List<Grade> getAllGrades();
    Grade getGrade(Long id);
    Grade saveGrade(Grade grade);
    void deleteGrade(Long id);
}