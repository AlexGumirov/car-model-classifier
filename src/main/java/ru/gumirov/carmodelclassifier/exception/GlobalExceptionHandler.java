package ru.gumirov.carmodelclassifier.exception;

import java.util.*;

import jakarta.persistence.*;
import jakarta.servlet.http.*;
import jakarta.validation.*;
import lombok.*;
import org.springframework.dao.*;
import org.springframework.http.*;
import org.springframework.validation.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.*;

@RequiredArgsConstructor
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ErrorResponseFactory errorResponseFactory;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(
        MethodArgumentNotValidException ex,
        HttpServletRequest request
    ) {
        Map<String, String> validationErrors = new LinkedHashMap<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.BAD_REQUEST,
            "Ошибка валидации входных данных",
            request.getRequestURI(),
            validationErrors
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleConstraintViolationException(
        ConstraintViolationException ex,
        HttpServletRequest request
    ) {
        Map<String, String> validationErrors = new LinkedHashMap<>();

        for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
            validationErrors.put(
                violation.getPropertyPath().toString(),
                violation.getMessage()
            );
        }

        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.BAD_REQUEST,
            "Ошибка валидации параметров запроса",
            request.getRequestURI(),
            validationErrors
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(
        IllegalArgumentException ex,
        HttpServletRequest request
    ) {
        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.BAD_REQUEST,
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleEntityNotFoundException(
        EntityNotFoundException ex,
        HttpServletRequest request
    ) {
        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.NOT_FOUND,
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleDataIntegrityViolationException(
        DataIntegrityViolationException ex,
        HttpServletRequest request
    ) {
        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.CONFLICT,
            "Нарушено ограничение целостности данных",
            request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(
        Exception ex,
        HttpServletRequest request
    ) {
        ErrorResponseDto response = errorResponseFactory.build(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Внутренняя ошибка сервера",
            request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

}
