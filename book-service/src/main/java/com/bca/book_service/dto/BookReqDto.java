package com.bca.book_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
public class BookReqDto {
    @NotBlank(message = "Field is Blank!")
    @NotNull(message = "Field is Mandatory!")
    private String title;

    @NotBlank(message = "Field is Blank!")
    @NotNull(message = "Field is Mandatory!")
    private String author;
}
