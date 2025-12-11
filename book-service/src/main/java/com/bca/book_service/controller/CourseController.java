package com.bca.book_service.controller;
import com.bca.book_service.dto.apiResponseDto.SuccessResponseDto;
import com.bca.book_service.entity.CourseEntity;
import com.bca.book_service.service.CourseService;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping("/get/{id}")
    public ResponseEntity<SuccessResponseDto<CourseEntity>> getCourseById(@PathVariable Long id) {
        CourseEntity res = courseService.getCourseOnly(id);
        System.out.println(Hibernate.isInitialized(res.getLessons())); // not loaded
        res.getLessons().size();
        System.out.println(Hibernate.isInitialized(res.getLessons())); // loaded
        return ResponseEntity.ok().body(
                new SuccessResponseDto<>(res));
    }

    @PostMapping("/create")
    public ResponseEntity<SuccessResponseDto<CourseEntity>> createCourseAlwaysFailed() {
        courseService.createRollback();
        return ResponseEntity.ok().body(
                new SuccessResponseDto<>(null));
    }
}
