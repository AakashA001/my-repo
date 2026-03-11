package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.*;

import java.util.List;

public interface FacultyService {
    List<Notification> getNotifications(Long facultyId);
    List<Exam> getUpcomingExams(Long facultyId);
    List<Course> getAssignedCourses(Long facultyId);

    LearningMaterial uploadLearningMaterial(LearningMaterial material);
    Exam createExam(Exam exam);
    Grade addGrade(Grade grade);
    PerformanceMetric trackPerformance(Long studentId);
    Notification sendNotification(Notification notification);
    Course updateCourseStatus(Long courseId, String status);

    // Faculty CRUD
    List<Faculty> getAllFaculty();
    Faculty getFaculty(Long id);
    Faculty saveFaculty(Faculty faculty);
    void deleteFaculty(Long id);
    Exam createExam(Exam exam, Long courseId);
    List<Course> getAllCourses();
    Course getCourse(Long id);
    Course saveCourse(Course course);
    void deleteCourse(Long id);
    List<LearningMaterial> getAllMaterials();
    LearningMaterial getMaterial(Long id);
    LearningMaterial saveMaterial(LearningMaterial material);
    void deleteMaterial(Long id);
    List<Exam> getAllExams();
    Exam getExam(Long id);
    Exam saveExam(Exam exam);
    void deleteExam(Long id);
    List<Grade> getAllGrades();
    Grade getGrade(Long id);
    Grade saveGrade(Grade grade);
    void deleteGrade(Long id);
    List<Notification> getAllNotifications();
    Notification getNotification(Long id);
    List<PerformanceMetric> getAllMetrics();
    Notification saveNotification(Notification notification);
    PerformanceMetric getMetric(Long id);
    void deleteNotification(Long id);
    PerformanceMetric saveMetric(PerformanceMetric metric);
    void deleteMetric(Long id);
    PerformanceMetric trackPerformance(Long courseId, Long studentId);
}