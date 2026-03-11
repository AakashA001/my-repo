package com.cts.eduLink.service.impl;

import com.cts.eduLink.application.entity.*;
import com.cts.eduLink.repository.*;
import com.cts.eduLink.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class FacultyServiceImpl implements FacultyService {

    private static final Logger logger = LoggerFactory.getLogger(FacultyServiceImpl.class);

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private LearningMaterialRepository learningMaterialRepository;

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private PerformanceMetricRepository performanceMetricRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public List<Course> getAssignedCourses(Long facultyId) {
        return courseRepository.findByFacultySet_Id(facultyId);
    }

    @Override
    public List<Notification> getNotifications(Long facultyId) {
        // assuming notifications are linked to AppUser (faculty) via id
        return notificationRepository.findByAppUser_Id(facultyId);
    }

    @Override
    public List<Exam> getUpcomingExams(Long facultyId) {
        // simplistic example; real logic would depend on course association
        List<Course> courses = getAssignedCourses(facultyId);
        return examRepository.findByCourseInAndExamLocalDateTimeAfter(courses, LocalDate.now().atStartOfDay());
    }

    @Override
    public LearningMaterial uploadLearningMaterial(LearningMaterial material) {
        // Validate that the course_id exists
        if (material.getCourseId() != null) {
            List<Course> allCourses = courseRepository.findAll();

            if (allCourses.isEmpty()) {
                // Create a default course if the table is empty
                Course defaultCourse = new Course();
                defaultCourse.setCourseId(1L); // Default ID
                defaultCourse.setCourseTitle("Default Course");
                defaultCourse.setCourseStatus("Active");
                courseRepository.save(defaultCourse);
                allCourses = courseRepository.findAll();
            }

            Optional<Course> course = courseRepository.findById(material.getCourseId());
            if (course.isEmpty()) {
                // Fetch all valid course IDs
                String validCourseIds = allCourses.stream()
                        .map(c -> c.getCourseId().toString())
                        .collect(Collectors.joining(", "));

                String errorMessage = "Invalid course_id: " + material.getCourseId() + ". Course does not exist. Valid course IDs are: [" + validCourseIds + "]";
                logger.error(errorMessage);
                throw new IllegalArgumentException(errorMessage);
            }
            material.setCourse(course.get());
        } else {
            String errorMessage = "course_id cannot be null.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        return learningMaterialRepository.save(material);
    }

    @Override
    public Exam createExam(Exam exam, Long courseId) {
        if (courseId == null) {
            String errorMessage = "course_id cannot be null or invalid.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        logger.info("Fetching course with ID: " + courseId);

        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isEmpty()) {
            logger.error("Course with ID " + courseId + " not found in the database.");
            logger.info("Available courses in the database: " + courseRepository.findAll());
            String errorMessage = "Invalid course_id: " + courseId + ". Course does not exist.";
            throw new IllegalArgumentException(errorMessage);
        }

        exam.setCourse(course.get());

        if (exam.getExamName() == null || exam.getExamName().isEmpty()) {
            String errorMessage = "exam_name cannot be null or empty.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        if (exam.getExamLocalDateTime() == null) {
            String errorMessage = "exam_local_date_time cannot be null.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        if (exam.getExamStatus() == null || exam.getExamStatus().isEmpty()) {
            String errorMessage = "exam_status cannot be null or empty.";
            logger.error(errorMessage);
            throw new IllegalArgumentException(errorMessage);
        }

        return examRepository.save(exam);
    }

    @Override
    public Grade addGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    @Override
    public PerformanceMetric trackPerformance(Long studentId) {
        return null;
    }

    @Override
    public PerformanceMetric trackPerformance(Long courseId, Long studentId) {
        Optional<PerformanceMetric> metric = performanceMetricRepository.findByCourse_IdAndStudent_Id(courseId, studentId);
        return metric.orElse(null);
    }

    @Override
    public Notification sendNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public Course updateCourseStatus(Long courseId, String status) {
        Optional<Course> c = courseRepository.findById(courseId);
        if (c.isPresent()) {
            Course course = c.get();
            course.setCourseStatus(status);
            return courseRepository.save(course);
        }
        return null;
    }

    // generic CRUD
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public Course saveCourse(Course course) {
        System.out.println("Saving course: " + course);
        if (course.getCourseId() == null) {
            System.out.println("Warning: courseId is null");
        }
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public List<LearningMaterial> getAllMaterials() {
        return learningMaterialRepository.findAll();
    }

    @Override
    public LearningMaterial getMaterial(Long id) {
        return learningMaterialRepository.findById(id).orElse(null);
    }

    @Override
    public LearningMaterial saveMaterial(LearningMaterial material) {
        return learningMaterialRepository.save(material);
    }

    @Override
    public void deleteMaterial(Long id) {
        learningMaterialRepository.deleteById(id);
    }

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
    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }

    @Override
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    @Override
    public Grade getGrade(Long id) {
        return gradeRepository.findById(id).orElse(null);
    }

    @Override
    public Grade saveGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    @Override
    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @Override
    public Notification getNotification(Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    @Override
    public Notification saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

    @Override
    public List<PerformanceMetric> getAllMetrics() {
        return performanceMetricRepository.findAll();
    }

    @Override
    public PerformanceMetric getMetric(Long id) {
        return performanceMetricRepository.findById(id).orElse(null);
    }

    @Override
    public PerformanceMetric saveMetric(PerformanceMetric metric) {
        return performanceMetricRepository.save(metric);
    }

    @Override
    public void deleteMetric(Long id) {
        performanceMetricRepository.deleteById(id);
    }

    // Faculty CRUD
    @Override
    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    @Override
    public Faculty getFaculty(Long id) {
        return facultyRepository.findById(id).orElse(null);
    }

    @Override
    public Faculty saveFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    @Override
    public void deleteFaculty(Long id) {
        facultyRepository.deleteById(id);
    }

    @Override
    public Exam createExam(Exam exam) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createExam'");
    }
}