package com.bca.book_service.dto.apiResponseDto;

import lombok.Data;
import lombok.EqualsAndHashCode;

// Response Class for Successful API Response
@EqualsAndHashCode(callSuper = true)
@Data
public class SuccessResponseDto<T> extends BaseResponseDto{
    private T data;

    public SuccessResponseDto(T data) {
        super("2000","Success","OK");
        this.data = data;
    }
}
