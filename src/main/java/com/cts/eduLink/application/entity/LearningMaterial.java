package com.cts.eduLink.application.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.io.File;
import java.time.LocalDateTime;

@Entity
@Data
public class LearningMaterial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("learning_material_title")
    private String learningMaterialTitle;

    @JsonProperty("learning_material_file")
    private String learningMaterialFile;

    @JsonProperty("learning_material_uploaded_date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime learningMaterialUploadedDate;

    @JsonProperty("learning_material_status")
    private String learningMaterialStatus;

    @JsonProperty("course_id")
    @Transient
    private Long courseId;

    @PostLoad
    public void postLoad() {
        if (this.course != null) {
            this.courseId = this.course.getId();
        }
    }

    @PrePersist
    @PreUpdate
    public void prePersistOrUpdate() {
        if (this.courseId != null) {
            this.course = new Course();
            this.course.setId(this.courseId);
        }
    }

    @JsonProperty("course_id")
    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "id")
    private Course course;

    @JsonProperty("course_id")
    public Long getCourseId() {
        return courseId;
    }

    @JsonProperty("course_id")
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    @JsonIgnore
    public Course getCourse() {
        return course;
    }

    @JsonIgnore
    public void setCourse(Course course) {
        this.course = course;
    }
}
