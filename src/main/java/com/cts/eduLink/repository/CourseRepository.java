package com.cts.eduLink.repository;

import com.cts.eduLink.application.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByFacultySet_Id(Long facultyId);
}
