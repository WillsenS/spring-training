package com.bca.book_service.service;

import com.bca.book_service.dto.BookReqDto;
import com.bca.book_service.dto.BookRespDto;
import com.bca.book_service.entity.BookEntity;
import com.bca.book_service.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public BookRespDto saveBook(BookReqDto request) {
        BookEntity entity = BookEntity.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .publishDate(LocalDate.now()).build();

        entity = bookRepository.saveAndFlush(entity);

        BookRespDto response = BookRespDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .author(entity.getAuthor())
                .year(entity.getPublishDate().getYear())
                .build();

        return response;
    }

    public List<BookRespDto> getAllBook() {
        int a = 5/0;
        List<BookEntity> bookEntities = bookRepository.findAll();
        List<BookRespDto> res = new ArrayList<>();

        bookEntities.forEach(each -> {
            BookRespDto response = BookRespDto.builder()
                    .id(each.getId())
                    .title(each.getTitle())
                    .author(each.getAuthor())
                    .year(each.getPublishDate().getYear())
                    .build();
            res.add(response);
        });
        return res;
    }

    public Page<BookRespDto> getPage(Pageable pageable) {
        Page<BookEntity> entityPage = bookRepository.findAll(pageable);
        Page<BookRespDto> res = entityPage.map( each -> {
            BookRespDto bookRespDto = BookRespDto.builder()
                    .id(each.getId())
                    .title(each.getTitle())
                    .author(each.getAuthor()).build();
            return bookRespDto;
        });
        return res;
    }
}
