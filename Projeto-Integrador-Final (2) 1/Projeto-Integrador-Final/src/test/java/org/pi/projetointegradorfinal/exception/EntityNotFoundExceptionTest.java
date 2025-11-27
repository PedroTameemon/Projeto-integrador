package org.pi.projetointegradorfinal.exception;

import org.junit.jupiter.api.Test;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class EntityNotFoundExceptionTest {

    @Test
    void deveRetornarNotFoundQuandoEntidadeNaoEncontrada() {
        EntityNotFoundException exception = new EntityNotFoundException("Servidor não encontrado");

        ResponseEntity<ApiResponse<Object>> response = exception.handleEntityNotFound(exception);

        assertEquals(404, response.getStatusCodeValue());
        assertEquals("Servidor não encontrado", response.getBody().getMessage());
        assertFalse(response.getBody().isSuccess());
    }

    @Test
    void deveConterMensagemDaExcecao() {
        EntityNotFoundException ex = new EntityNotFoundException("Item ausente");
        assertEquals("Item ausente", ex.getMessage());
    }
}
