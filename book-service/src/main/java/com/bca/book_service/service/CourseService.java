package com.bca.book_service.service;

import com.bca.book_service.dto.BookReqDto;
import com.bca.book_service.dto.BookRespDto;
import com.bca.book_service.entity.BookEntity;
import com.bca.book_service.entity.CourseEntity;
import com.bca.book_service.repository.BookRepository;
import com.bca.book_service.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repository;

    public List<CourseEntity> getCourse() {
        CourseEntity courseEntity = repository.findById(1L).orElse(null);
        System.out.println(courseEntity.getId());
        System.out.println(courseEntity.getName());
        System.out.println(courseEntity.getInstructor());
        System.out.println(courseEntity.getLessons());
        return Collections.singletonList(courseEntity);
    }

    public CourseEntity getCourseOnly(Long id) {
        return repository.findById(id).orElse(null);
    }


    @Transactional
    public void createRollback() {
        CourseEntity c1 = CourseEntity.builder().name("A").build();
        CourseEntity c2 = CourseEntity.builder().name("B").build();
        repository.save(c1);
        if (1 == 1) throw new RuntimeException("Simulasi Error");
        repository.save(c2);
    }
}
