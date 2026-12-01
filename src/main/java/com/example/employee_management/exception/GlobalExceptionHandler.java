package com.example.employee_management.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //tells spring that this class will handle exceptions globally for all controllers
public class GlobalExceptionHandler {
 @ExceptionHandler (ResourceNotFoundException.class) 
 public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex){
    ApiError body=new ApiError(
        HttpStatus.NOT_FOUND.value(),
        HttpStatus.NOT_FOUND.getReasonPhrase(),
        ex.getMessage(),
        null,
        LocalDateTime.now()
    );
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
}
@ExceptionHandler(DuplicateEmailException.class)
public ResponseEntity<ApiError> handleDuplicate(DuplicateEmailException ex){
    ApiError body=new ApiError(
        HttpStatus.CONFLICT.value(),
        HttpStatus.CONFLICT.getReasonPhrase(),
        ex.getMessage(),
        null,
        LocalDateTime.now()
    );
    return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
}

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex){
    Map<String, String> errors=new HashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(fe-> errors.put(fe.getField(),fe.getDefaultMessage()));
    ApiError body=new ApiError(
        HttpStatus.BAD_REQUEST.value(),
        HttpStatus.BAD_REQUEST.getReasonPhrase(),
        "Validation failed",
        errors,
        LocalDateTime.now()
    );
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
} 
}
