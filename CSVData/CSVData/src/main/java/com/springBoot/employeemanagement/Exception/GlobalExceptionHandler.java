package com.springBoot.employeemanagement.Exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(
            MethodArgumentNotValidException ex
    ){
        Map<String,String> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(e->
                        errors.put(e.getField(),e.getDefaultMessage()));

        Map<String,Object> response = new LinkedHashMap<>();
        response.put("Status",HttpStatus.BAD_REQUEST.value());
        response.put("Message","Validation Failed");
        response.put("Response",errors);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String,Object>> employeeNotFoundException(
            EmployeeNotFoundException ex){
        Map<String,Object> error = new LinkedHashMap<>();
        error.put("Status",HttpStatus.NOT_FOUND.value());
        error.put("Message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>>
    handleDataIntegrityViolation(DataIntegrityViolationException ex){
        Map<String,Object> error = new LinkedHashMap<>();
        error.put("Status", HttpStatus.CONFLICT.value());
        error.put("Message","A record with this email already exists");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<Map<String,Object>>
    handleMultipartException(MultipartException ex){
        Map<String,Object> errorResponse = Map.of(
                "TimeStamp", LocalDateTime.now(),
                "Status",HttpStatus.BAD_REQUEST.value(),
                "Error","Bad Request",
                "Message",ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
}
