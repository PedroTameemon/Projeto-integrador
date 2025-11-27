package org.pi.projetointegradorfinal.exception;

import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

import static org.aspectj.weaver.tools.cache.SimpleCacheFactory.path;

/**
 * Manipulador global de exceções da aplicação.
 * Converte exceções em respostas JSON padronizadas via {@link ApiResponse}.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Trata exceções genéricas (não previstas).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {
        if (path.startsWith("/actuator")) {
            throw new RuntimeException(ex); // deixa o Actuator lidar com isso
        }

        logger.error("❌ Erro inesperado: {}", ex.getMessage(), ex);

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                "Erro interno do servidor. Tente novamente mais tarde.",
                null
        );
        response.setTimestamp(Instant.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    /**
     * Trata erros de validação em requisições REST (ex: @Valid falhou).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
        var errorMessage = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .findFirst()
                .map(err -> err.getDefaultMessage())
                .orElse("Erro de validação");

        logger.warn("⚠️ Erro de validação: {}", errorMessage);

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                errorMessage,
                null
        );
        response.setTimestamp(Instant.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * Trata IllegalArgumentException (dados inválidos em requisições ou serviços).
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(IllegalArgumentException ex) {
        logger.warn("⚠️ Argumento inválido: {}", ex.getMessage());
        ApiResponse<Object> response = new ApiResponse<>(false, ex.getMessage(), null);
        response.setTimestamp(Instant.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
