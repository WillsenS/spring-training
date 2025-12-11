package com.bca.book_service.dto;

import lombok.*;

@Data
@Builder
public class BookRespDto {
    private Long id;
    private String title;
    private String author;
    private Integer year;
}
