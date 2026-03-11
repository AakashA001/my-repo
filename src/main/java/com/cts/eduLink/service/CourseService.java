package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.Course;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();
    Course getCourse(Long id);
    Course saveCourse(Course course);
    void deleteCourse(Long id);
}