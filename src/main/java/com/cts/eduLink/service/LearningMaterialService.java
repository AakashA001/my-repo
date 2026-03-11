package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.LearningMaterial;
import java.util.List;

public interface LearningMaterialService {
    List<LearningMaterial> getAllMaterials();
    LearningMaterial getMaterial(Long id);
    LearningMaterial saveMaterial(LearningMaterial material);
    void deleteMaterial(Long id);
}