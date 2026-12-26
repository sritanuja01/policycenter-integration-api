package com.insurance.policycenter.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;
import java.util.HashMap;

import org.springframework.web.bind.MethodArgumentNotValidException;
import com.insurance.policycenter.exception.DuplicateEmailException;
import org.springframework.web.HttpRequestMethodNotSupportedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleAccountNotFound(
            AccountNotFoundException ex,
            HttpServletRequest request) {

        ApiErrorResponse error = new ApiErrorResponse();

        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setError("ACCOUNT_NOT_FOUND");
        error.setMessage(ex.getMessage());
        error.setPath(request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    @ExceptionHandler(PolicyNotFoundException.class)
public ResponseEntity<ApiErrorResponse> handlePolicyNotFound(
        PolicyNotFoundException ex,
        HttpServletRequest request) {

    ApiErrorResponse error = new ApiErrorResponse();
    error.setTimestamp(LocalDateTime.now());
    error.setStatus(HttpStatus.NOT_FOUND.value());
    error.setError("POLICY_NOT_FOUND");
    error.setMessage(ex.getMessage());
    error.setPath(request.getRequestURI());

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
}

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalState(IllegalStateException ex, HttpServletRequest request) {
        ApiErrorResponse error = new ApiErrorResponse();
        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.CONFLICT.value());
        error.setError("INVALID_POLICY_STATE");
        error.setMessage(ex.getMessage());
        error.setPath(request.getRequestURI());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        ApiErrorResponse error = new ApiErrorResponse();
        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setError("INVALID_REQUEST");
        error.setMessage(ex.getMessage());
        error.setPath(request.getRequestURI()); 

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, Object>> handleValidationErrors(
        MethodArgumentNotValidException ex,
        HttpServletRequest request) {

    Map<String, String> fieldErrors = new HashMap<>();

    ex.getBindingResult().getFieldErrors().forEach(error ->
        fieldErrors.put(error.getField(), error.getDefaultMessage())
    );

    Map<String, Object> response = new HashMap<>();

    response.put("timestamp", LocalDateTime.now());
    response.put("status", HttpStatus.BAD_REQUEST.value());
    response.put("error", "VALIDATION_FAILED");
    response.put("message", "Request validation failed");
    response.put("path", request.getRequestURI());
    response.put("fieldErrors", fieldErrors);

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
}
@ExceptionHandler(DuplicateEmailException.class)
public ResponseEntity<ApiErrorResponse> handleDuplicateEmail(
        DuplicateEmailException ex,
        HttpServletRequest request) {

    ApiErrorResponse error = new ApiErrorResponse();

    error.setTimestamp(LocalDateTime.now());
    error.setStatus(HttpStatus.CONFLICT.value());
    error.setError("DUPLICATE_EMAIL");
    error.setMessage(ex.getMessage());
    error.setPath(request.getRequestURI());

    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(error);
}
@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
public ResponseEntity<ApiErrorResponse> handleMethodNotSupported(
        HttpRequestMethodNotSupportedException ex,
        HttpServletRequest request) {

    ApiErrorResponse error = new ApiErrorResponse();

    error.setTimestamp(LocalDateTime.now());
    error.setStatus(HttpStatus.METHOD_NOT_ALLOWED.value());
    error.setError("METHOD_NOT_ALLOWED");
    error.setMessage(ex.getMessage());
    error.setPath(request.getRequestURI());

    return ResponseEntity
            .status(HttpStatus.METHOD_NOT_ALLOWED)
            .body(error);
}
}