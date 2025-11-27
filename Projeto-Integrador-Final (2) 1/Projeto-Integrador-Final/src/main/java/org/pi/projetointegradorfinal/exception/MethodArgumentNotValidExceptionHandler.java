package org.pi.projetointegradorfinal.exception;

import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class MethodArgumentNotValidExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(MethodArgumentNotValidExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(MethodArgumentNotValidException ex) {
        String errorMessages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));  // Coleta todos os erros em uma única string

        logger.warn("Erro de validação: {}", errorMessages);

        ApiResponse<Object> body = ApiResponse.error(errorMessages);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}