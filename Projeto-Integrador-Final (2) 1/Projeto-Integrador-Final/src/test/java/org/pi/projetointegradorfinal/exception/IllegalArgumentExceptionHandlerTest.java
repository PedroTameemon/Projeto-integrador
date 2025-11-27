package org.pi.projetointegradorfinal.exception;

import org.junit.jupiter.api.Test;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class IllegalArgumentExceptionHandlerTest {

    private final IllegalArgumentExceptionHandler handler = new IllegalArgumentExceptionHandler();

    @Test
    void deveRetornarBadRequestParaArgumentoInvalido() {
        IllegalArgumentException ex = new IllegalArgumentException("Valor inválido");
        ResponseEntity<ApiResponse<Object>> response = handler.handleIllegalArgument(ex);

        assertEquals(400, response.getStatusCodeValue());
        assertEquals("Valor inválido", response.getBody().getMessage());
        assertFalse(response.getBody().isSuccess());
    }
}
