package com.cts.eduLink.repository;

import com.cts.eduLink.application.entity.PerformanceMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerformanceMetricRepository extends JpaRepository<PerformanceMetric, Long> {
    Optional<PerformanceMetric> findByCourse_IdAndStudent_Id(Long courseId, Long studentId);
}
