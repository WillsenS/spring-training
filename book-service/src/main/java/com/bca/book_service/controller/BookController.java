package com.bca.book_service.controller;

import com.bca.book_service.dto.apiResponseDto.SuccessResponseDto;
import com.bca.book_service.dto.BookReqDto;
import com.bca.book_service.dto.BookRespDto;
import com.bca.book_service.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/create")
    public ResponseEntity<SuccessResponseDto<BookRespDto>> createBook(@RequestBody @Valid BookReqDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new SuccessResponseDto<>(bookService.saveBook(request)));
    }

    @GetMapping("/getAll")
    public ResponseEntity<SuccessResponseDto<List<BookRespDto>>> getAllBooks() {
        return ResponseEntity.ok().body(
                new SuccessResponseDto<>(bookService.getAllBook()));
    }
}
