package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.PerformanceMetric;
import java.util.List;

public interface PerformanceMetricService {
    List<PerformanceMetric> getAllMetrics();
    PerformanceMetric getMetric(Long id);
    PerformanceMetric saveMetric(PerformanceMetric metric);
    void deleteMetric(Long id);
}