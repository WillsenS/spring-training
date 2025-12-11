    package com.bca.book_service.entity;

    import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Builder;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.time.LocalDate;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Table(name = "courses")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class CourseEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String instructor;

        @OneToMany(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
        @JsonIgnoreProperties("course")
        private List<LessonEntity> lessons = new ArrayList<>();
    }
