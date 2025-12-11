package id.bca.train_service.dto.apiResponseDto;

import lombok.Data;

// Base Response Class for API Response
// Used for General Error (Runtime Exception) and parents for other ApiResponseDTO
@Data
public class BaseResponseDto {
    private String code;
    private String message;
    private String status;

    public BaseResponseDto() {
    }

    public BaseResponseDto(String code, String message, String status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }
}
