package com.bca.book_service.service.paging;

import com.bca.book_service.dto.BookReqDto;
import com.bca.book_service.dto.BookRespDto;
import com.bca.book_service.entity.BookEntity;
import com.bca.book_service.repository.BookRepository;
import com.bca.book_service.repository.paging.BookPaginationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.net.ContentHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookPaginationService {

    @Autowired
    private BookPaginationRepository bookPaginationRepository;

    public Page<BookRespDto> getPage(Pageable pageable) {
        Page<BookEntity> entityPage = bookPaginationRepository.findAll(pageable);
        Page<BookRespDto> res = entityPage.map( each -> {
            BookRespDto bookRespDto = BookRespDto.builder()
                    .id(each.getId())
                    .title(each.getTitle())
                    .author(each.getAuthor()).build();
            return bookRespDto;
        });
        return res;
    }

    public Page<BookEntity> findByAuthor(String author, int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return bookPaginationRepository.findBooksByAuthor(author, pageable);
    }
}
