package com.bca.book_service.dto.apiResponseDto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

// Response Class for Validation Fail API Response
@EqualsAndHashCode(callSuper = true)
@Data
public class FailedValidationResponseDto extends BaseResponseDto{
    private Map<String,Object> error_field;

    public FailedValidationResponseDto(Map<String,Object> errorField) {
        super("9000", "Validation failed", "ERROR");
        this.error_field = errorField;
    }
}
