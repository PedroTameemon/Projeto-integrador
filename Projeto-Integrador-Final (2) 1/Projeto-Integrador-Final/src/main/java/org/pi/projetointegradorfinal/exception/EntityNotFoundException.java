package org.pi.projetointegradorfinal.exception;

import ch.qos.logback.classic.Logger;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.slf4j.LoggerFactory;

public class EntityNotFoundException extends RuntimeException {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(EntityNotFoundException.class);

    public EntityNotFoundException(String message) {
        super(message);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleEntityNotFound(EntityNotFoundException ex) {
        logger.warn("Entidade não encontrada: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @Override
    public String getMessage() {
        return super.getMessage();  // Retorna a mensagem da exceção
    }
}
