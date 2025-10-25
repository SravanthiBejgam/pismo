package com.test.pismo.error;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler({BadRequestException.class, MethodArgumentNotValidException.class})
  public ResponseEntity<ApiError> handleBadRequest(Exception ex, HttpServletRequest req){
    String msg = ex instanceof MethodArgumentNotValidException manv
        ? manv.getBindingResult().getFieldErrors().stream()
            .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
            .findFirst().orElse("validation error")
        : ex.getMessage();
    log.warn("400 {} - {}", req.getRequestURI(), msg);
    return ResponseEntity.badRequest().body(ApiError.of(org.springframework.http.HttpStatus.BAD_REQUEST, msg, req.getRequestURI()));
  }

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req){
    log.warn("404 {} - {}", req.getRequestURI(), ex.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiError.of(HttpStatus.NOT_FOUND, ex.getMessage(), req.getRequestURI()));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handle500(Exception ex, HttpServletRequest req){
    log.error("500 {} - {}", req.getRequestURI(), ex.getMessage(), ex);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiError.of(HttpStatus.INTERNAL_SERVER_ERROR, "unexpected error", req.getRequestURI()));
  }
}
