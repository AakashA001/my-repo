package com.cts.eduLink.controller;

import com.cts.eduLink.application.entity.PerformanceMetric;
import com.cts.eduLink.service.PerformanceMetricService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metric")
public class PerformanceMetricController {

    @Autowired
    private PerformanceMetricService performanceMetricService;

    @GetMapping
    public List<PerformanceMetric> getAllMetrics() {
        return performanceMetricService.getAllMetrics();
    }

    @GetMapping("/{id}")
    public PerformanceMetric getMetricById(@PathVariable Long id) {
        return performanceMetricService.getMetric(id);
    }

    @PutMapping
    public PerformanceMetric updateMetric(@RequestBody PerformanceMetric metric) {
        return performanceMetricService.saveMetric(metric);
    }

    @DeleteMapping("/{id}")
    public void deleteMetric(@PathVariable Long id) {
        performanceMetricService.deleteMetric(id);
    }
}