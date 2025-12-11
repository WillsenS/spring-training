package com.bca.book_service.repository;

import com.bca.book_service.entity.BookEntity;
import com.bca.book_service.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity,Long> {
}
