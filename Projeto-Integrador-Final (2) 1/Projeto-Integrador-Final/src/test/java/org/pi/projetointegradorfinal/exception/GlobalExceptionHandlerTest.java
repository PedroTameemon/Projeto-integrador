package org.pi.projetointegradorfinal.exception;

import org.junit.jupiter.api.Test;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void deveTratarExcecaoGeral() {
        Exception ex = new Exception("Falha inesperada");
        ResponseEntity<ApiResponse<Object>> response = handler.handleGeneralException(ex);

        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().getMessage().contains("Erro interno"));
        assertFalse(response.getBody().isSuccess());
    }

    @Test
    void deveTratarIllegalArgumentException() {
        IllegalArgumentException ex = new IllegalArgumentException("ID inválido");
        ResponseEntity<ApiResponse<Object>> response = handler.handleIllegalArgument(ex);

        assertEquals(400, response.getStatusCodeValue());
        assertEquals("ID inválido", response.getBody().getMessage());
        assertFalse(response.getBody().isSuccess());
    }

    @Test
    void deveTratarMethodArgumentNotValidException() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "dto");
        bindingResult.addError(new FieldError("dto", "campo", "não pode ser nulo"));
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ApiResponse<Object>> response = handler.handleValidationException(ex);

        assertEquals(400, response.getStatusCodeValue());
        assertTrue(response.getBody().getMessage().contains("não pode ser nulo"));
        assertFalse(response.getBody().isSuccess());
    }
}
