package com.cts.eduLink.service.impl;

import com.cts.eduLink.application.entity.LearningMaterial;
import com.cts.eduLink.repository.LearningMaterialRepository;
import com.cts.eduLink.service.LearningMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearningMaterialServiceImpl implements LearningMaterialService {

    @Autowired
    private LearningMaterialRepository learningMaterialRepository;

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
}