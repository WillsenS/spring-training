package com.bca.book_service.controller.paging;

import com.bca.book_service.dto.BookReqDto;
import com.bca.book_service.dto.BookRespDto;
import com.bca.book_service.dto.apiResponseDto.SuccessResponseDto;
import com.bca.book_service.entity.BookEntity;
import com.bca.book_service.service.BookService;
import com.bca.book_service.service.paging.BookPaginationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paging-books")
public class BookPaginationController {
    @Autowired
    private BookPaginationService bookPaginationService;

    @GetMapping("/get-dto") // fetch dto list based on pageable param
    public ResponseEntity<SuccessResponseDto<List<BookRespDto>>> getPage(Pageable pageable) {
        return ResponseEntity.ok().body(
                new SuccessResponseDto<>(bookPaginationService.getPage(pageable).getContent()));
    }

    @GetMapping("/get-author") // fetch page based on param
    public ResponseEntity<SuccessResponseDto<Page<BookEntity>>> getAuthor(
            @RequestParam String author,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                new SuccessResponseDto<>(bookPaginationService.findByAuthor(author,page,size)));
    }
}
