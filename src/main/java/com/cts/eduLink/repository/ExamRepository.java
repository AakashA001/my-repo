package com.cts.eduLink.repository;

import com.cts.eduLink.application.entity.Exam;
import com.cts.eduLink.application.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByCourseInAndExamLocalDateTimeAfter(List<Course> courses, LocalDateTime from);
}
