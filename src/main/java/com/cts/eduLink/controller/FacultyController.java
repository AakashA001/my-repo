package com.cts.eduLink.controller;

import com.cts.eduLink.application.entity.*;
import com.cts.eduLink.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {

    private static final Logger logger = LoggerFactory.getLogger(FacultyController.class);

    @Autowired
    private FacultyService facultyService;

    @GetMapping("/{facultyId}/courses")
    public List<Course> viewCourses(@PathVariable Long facultyId) {
        logger.info("Received request to view courses for faculty: {}", facultyId);
        return facultyService.getAssignedCourses(facultyId);
    }

    @GetMapping("/{facultyId}/notifications")
    public List<Notification> notifications(@PathVariable Long facultyId) {
        logger.info("Received request to view notifications for faculty: {}", facultyId);
        return facultyService.getNotifications(facultyId);
    }

    @GetMapping("/{facultyId}/exams/upcoming")
    public List<Exam> upcomingExams(@PathVariable Long facultyId) {
        logger.info("Received request to view upcoming exams for faculty: {}", facultyId);
        return facultyService.getUpcomingExams(facultyId);
    }

    @PostMapping("/material")
    public LearningMaterial uploadMaterial(@RequestBody LearningMaterial material) {
        logger.info("Received request to upload material: {}", material);
        return facultyService.uploadLearningMaterial(material);
    }

    @PostMapping("/exam")
    public Exam createExam(@RequestBody Exam exam, @RequestParam("course_id") Long courseId) {
        logger.info("Received request to create exam: {}, course_id: {}", exam, courseId);
        return facultyService.createExam(exam, courseId);
    }

    @PostMapping("/grade")
    public Grade addGrade(@RequestBody Grade grade) {
        logger.info("Received request to add grade: {}", grade);
        return facultyService.addGrade(grade);
    }

    @GetMapping("/performance")
    public PerformanceMetric trackPerformance(@RequestParam Long courseId, @RequestParam Long studentId) {
        logger.info("Received request to track performance for course: {}, student: {}", courseId, studentId);
        return facultyService.trackPerformance(courseId, studentId);
    }

    @PostMapping("/notification")
    public Notification sendNotification(@RequestBody Notification notification) {
        logger.info("Received request to send notification: {}", notification);
        return facultyService.sendNotification(notification);
    }

    @PutMapping("/course/{id}/status")
    public Course updateCourseStatus(@PathVariable Long id, @RequestParam String status) {
        logger.info("Received request to update course status. Course ID: {}, Status: {}", id, status);
        return facultyService.updateCourseStatus(id, status);
    }

    // --- generic CRUD endpoints ---

    // learning materials
    @GetMapping("/material")
    public List<LearningMaterial> allMaterials() {
        return facultyService.getAllMaterials();
    }

    @GetMapping("/material/{id}")
    public LearningMaterial materialById(@PathVariable Long id) {
        return facultyService.getMaterial(id);
    }

    @PutMapping("/material")
    public LearningMaterial updateMaterial(@RequestBody LearningMaterial material) {
        return facultyService.saveMaterial(material);
    }

    @DeleteMapping("/material/{id}")
    public void deleteMaterial(@PathVariable Long id) {
        facultyService.deleteMaterial(id);
    }

    // exams
    @GetMapping("/exam")
    public List<Exam> allExams() {
        return facultyService.getAllExams();
    }

    @GetMapping("/exam/{id}")
    public Exam examById(@PathVariable Long id) {
        return facultyService.getExam(id);
    }

    @PutMapping("/exam")
    public Exam updateExam(@RequestBody Exam exam) {
        return facultyService.saveExam(exam);
    }

    @DeleteMapping("/exam/{id}")
    public void deleteExam(@PathVariable Long id) {
        facultyService.deleteExam(id);
    }

    // grades
    @GetMapping("/grade")
    public List<Grade> allGrades() {
        return facultyService.getAllGrades();
    }

    @GetMapping("/grade/{id}")
    public Grade gradeById(@PathVariable Long id) {
        return facultyService.getGrade(id);
    }

    @PutMapping("/grade")
    public Grade updateGrade(@RequestBody Grade grade) {
        return facultyService.saveGrade(grade);
    }

    @DeleteMapping("/grade/{id}")
    public void deleteGrade(@PathVariable Long id) {
        facultyService.deleteGrade(id);
    }

    // notifications
    @GetMapping("/notification")
    public List<Notification> allNotifs() {
        return facultyService.getAllNotifications();
    }

    @GetMapping("/notification/{id}")
    public Notification notifById(@PathVariable Long id) {
        return facultyService.getNotification(id);
    }

    @PutMapping("/notification")
    public Notification updateNotif(@RequestBody Notification notification) {
        return facultyService.saveNotification(notification);
    }

    @DeleteMapping("/notification/{id}")
    public void deleteNotif(@PathVariable Long id) {
        facultyService.deleteNotification(id);
    }

    // performance metrics
    @GetMapping("/metric")
    public List<PerformanceMetric> allMetrics() {
        return facultyService.getAllMetrics();
    }

    @GetMapping("/metric/{id}")
    public PerformanceMetric metricById(@PathVariable Long id) {
        return facultyService.getMetric(id);
    }

    @PutMapping("/metric")
    public PerformanceMetric updateMetric(@RequestBody PerformanceMetric metric) {
        return facultyService.saveMetric(metric);
    }

    @DeleteMapping("/metric/{id}")
    public void deleteMetric(@PathVariable Long id) {
        facultyService.deleteMetric(id);
    }

    // Faculty CRUD endpoints
    @GetMapping("/info")
    public List<Faculty> allFaculty() {
        return facultyService.getAllFaculty();
    }

    @GetMapping("/info/{id}")
    public Faculty facultyById(@PathVariable Long id) {
        return facultyService.getFaculty(id);
    }

    @PostMapping("/info")
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        logger.info("Received request to create faculty: {}", faculty);

        if (faculty.getFacultyGender() == null || faculty.getFacultyGender().isEmpty()) {
            String errorMessage = "faculty_gender cannot be null or empty.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        return facultyService.saveFaculty(faculty);
    }

    @PutMapping("/info")
    public Faculty updateFaculty(@RequestBody Faculty faculty) {
        return facultyService.saveFaculty(faculty);
    }

    @DeleteMapping("/info/{id}")
    public void deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
    }
}