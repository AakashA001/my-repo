package com.cts.eduLink.controller;

import com.cts.eduLink.application.entity.LearningMaterial;
import com.cts.eduLink.service.LearningMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/material")
public class LearningMaterialController {

    @Autowired
    private LearningMaterialService learningMaterialService;

    @GetMapping
    public List<LearningMaterial> getAllMaterials() {
        return learningMaterialService.getAllMaterials();
    }

    @GetMapping("/{id}")
    public LearningMaterial getMaterialById(@PathVariable Long id) {
        return learningMaterialService.getMaterial(id);
    }

    @PostMapping
    public LearningMaterial createMaterial(@RequestBody LearningMaterial material) {
        return learningMaterialService.saveMaterial(material);
    }

    @PutMapping
    public LearningMaterial updateMaterial(@RequestBody LearningMaterial material) {
        return learningMaterialService.saveMaterial(material);
    }

    @DeleteMapping("/{id}")
    public void deleteMaterial(@PathVariable Long id) {
        learningMaterialService.deleteMaterial(id);
    }
}