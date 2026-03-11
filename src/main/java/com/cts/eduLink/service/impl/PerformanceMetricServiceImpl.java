package com.cts.eduLink.service.impl;

import com.cts.eduLink.application.entity.PerformanceMetric;
import com.cts.eduLink.repository.PerformanceMetricRepository;
import com.cts.eduLink.service.PerformanceMetricService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerformanceMetricServiceImpl implements PerformanceMetricService {

    @Autowired
    private PerformanceMetricRepository performanceMetricRepository;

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
}