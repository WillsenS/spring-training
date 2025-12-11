package com.bca.book_service.utils.seeder;

import com.bca.book_service.entity.CourseEntity;
import com.bca.book_service.entity.LessonEntity;
import com.bca.book_service.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CourseSeeder implements CommandLineRunner {
    private final CourseRepository courseRepository;
    @Override
    public void run(String... args) {
        CourseEntity c = CourseEntity.builder()
                .name("Spring Boot Advanced")
                .instructor("Fajri Illahi")
                .build();

        LessonEntity l1 = LessonEntity.builder().topic("Lazy Loading").durationMinutes(20).course(c).build();
        LessonEntity l2 = LessonEntity.builder().topic("Eager Loading").durationMinutes(20).course(c).build();
        c.setLessons(List.of(l1,l2));
        courseRepository.save(c);
    }
}