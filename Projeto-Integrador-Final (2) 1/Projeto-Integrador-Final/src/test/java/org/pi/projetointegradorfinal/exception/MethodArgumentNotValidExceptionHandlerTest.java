package org.pi.projetointegradorfinal.exception;

import org.junit.jupiter.api.Test;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.*;

class MethodArgumentNotValidExceptionHandlerTest {

    private final MethodArgumentNotValidExceptionHandler handler = new MethodArgumentNotValidExceptionHandler();

    @Test
    void deveRetornarBadRequestComErrosDeValidacao() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "objeto");
        bindingResult.addError(new FieldError("objeto", "nome", "não pode ser vazio"));
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ApiResponse<Object>> response = handler.handleValidation(ex);

        assertEquals(400, response.getStatusCodeValue());
        assertTrue(response.getBody().getMessage().contains("nome: não pode ser vazio"));
        assertFalse(response.getBody().isSuccess());
    }
}
