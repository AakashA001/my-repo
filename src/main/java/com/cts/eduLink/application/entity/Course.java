package com.cts.eduLink.application.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Getter
@Setter
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @JsonProperty("course_id")
    private Long courseId;

    @JsonProperty("course_title")
    private String courseTitle;

    @JsonProperty("course_subject")
    private String courseSubject;

    @JsonProperty("course_grade_level")
    private String courseGradeLevel;

    @JsonProperty("course_credit")
    private int courseCredit;

    @JsonProperty("course_status")
    private String courseStatus;

    @JsonProperty("course_rating")
    private double courseRating;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<PerformanceMetric> metrics;

    @ManyToMany(mappedBy = "courseSet")
    private Set<Student> studentSet;

    @ManyToMany(mappedBy = "courseSet")
    private Set<Faculty> facultySet;

    @OneToMany(mappedBy = "course",cascade = CascadeType.ALL)
    private List<Exam> examList;

    @OneToMany(mappedBy = "course")
    private List<LearningMaterial> learningMaterialList;

}
