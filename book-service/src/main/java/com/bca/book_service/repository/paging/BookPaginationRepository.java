package com.bca.book_service.repository.paging;

import com.bca.book_service.entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookPaginationRepository extends JpaRepository<BookEntity,Integer> {

    @Query("select b from BookEntity b where b.author = :author")
    Page<BookEntity> findBooksByAuthor(String author, Pageable pageable);
}
