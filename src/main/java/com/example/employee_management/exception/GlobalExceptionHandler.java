package com.example.employee_management.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
}
