package com.cts.eduLink.application.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("exam_local_date_time")
    private LocalDateTime examLocalDateTime;

    @JsonProperty("exam_name")
    private String examName;

    @JsonProperty("exam_status")
    private String examStatus;

    @Transient
    @JsonProperty("course_id")
    private Long courseId;

    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Course course;

    @OneToMany(mappedBy = "exam")
    private List<Grade> gradeList;

    @PostLoad
    private void postLoad() {
        if (course != null) {
            this.courseId = course.getId();
        }
    }

    @PrePersist
    @PreUpdate
    private void prePersistOrUpdate() {
        if (courseId != null) {
            this.course = new Course();
            this.course.setId(courseId);
        }
    }
}
