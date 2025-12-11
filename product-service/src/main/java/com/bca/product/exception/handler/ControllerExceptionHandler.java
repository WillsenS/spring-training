package com.bca.product.exception.handler;

import com.bca.product.exception.MoviesNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.Map;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleException(RuntimeException e) {
        return ResponseEntity.badRequest().body(Map.of(
                "error_msg", e.getMessage()));
    }

    @ExceptionHandler(MoviesNotFoundException.class)
    public ResponseEntity<?> handleException(MoviesNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "http_status", HttpStatus.NOT_FOUND.value(),
                "movie_name", e.getMovieNames(),
                "error_msg", e.getMessage(),
                "timestamp" , LocalDateTime.now()));
    }
}
