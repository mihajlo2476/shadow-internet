package com.shadowinternet.shadowinternet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("status", 400);

        var fieldError = ex.getBindingResult().getFieldError();

        error.put("message", fieldError != null
                ? fieldError.getDefaultMessage() :
                "Validation Failed");

        error.put("field", fieldError != null
                ? fieldError.getField() :
                "Unknown Error");
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(
            ResponseStatusException ex) {
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("status",ex.getStatusCode().value());
        error.put("message",ex.getReason());

        return ResponseEntity.status(ex.getStatusCode()).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
            IllegalArgumentException ex){
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("status",400);
        error.put("message",ex.getMessage());

        return ResponseEntity.badRequest().body(error);
    }

}
