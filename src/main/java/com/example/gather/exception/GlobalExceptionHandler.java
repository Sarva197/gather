package com.example.gather.exception;

import com.example.gather.dto.ErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomAuthenticationException.class)
    public ResponseEntity<ErrorDto> handleActionFailureException(CustomAuthenticationException ex, HttpServletRequest request) {
        log.info("CustomAuthException: " + ex.getMessage());

        ErrorDto dto = ErrorDto.builder()
                .timeStamp(System.currentTimeMillis())
                .error(ex.getMessage())
                .status(ex.getStatusCode())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }

    @ExceptionHandler(ActionFailureException.class)
    public ResponseEntity<ErrorDto> handleActionFailureException(ActionFailureException ex, HttpServletRequest request) {

        log.info("ActionFailureException: " + ex.getMessage());

        ErrorDto dto = ErrorDto.builder()
                .timeStamp(System.currentTimeMillis())
                .error(ex.getMessage())
                .status(ex.getStatusCode())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }

    @ExceptionHandler(CustomAuthorizationException.class)
    public ResponseEntity<ErrorDto> handleActionFailureException(CustomAuthorizationException ex, HttpServletRequest request) {
        log.info("CustomAuthorizationException: " + ex.getMessage());

        ErrorDto dto = ErrorDto.builder()
                .timeStamp(System.currentTimeMillis())
                .error(ex.getMessage())
                .status(ex.getStatusCode())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(dto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception ex, HttpServletRequest request) {
        log.info("Exception: " + Arrays.toString(ex.getStackTrace()));

        ErrorDto dto = ErrorDto.builder()
                .timeStamp(System.currentTimeMillis())
                .error(ex.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }
}
