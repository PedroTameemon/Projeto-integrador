package org.pi.projetointegradorfinal.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * Classe genérica para padronizar as respostas da API.
 *
 * @param <T> tipo do dado retornado (payload)
 */
@Setter
@Getter
@Schema(description = "Modelo de resposta padrão para todas as APIs do sistema")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    @Schema(description = "Indica se a operação foi bem-sucedida")
    private boolean success;

    @Schema(description = "Mensagem descritiva do resultado da operação")
    private String message;

    @Schema(description = "Dados retornados pela requisição (pode ser nulo em erros)")
    private T data;

    @Schema(description = "Timestamp da resposta no padrão UTC")
    private Instant timestamp;

    // ─────────────────────────────────────────────────────────────────────────────

    public ApiResponse() {
        this.timestamp = Instant.now();
    }

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = Instant.now();
    }

    // ────────────────────────────── Métodos Fábrica ──────────────────────────────

    /**
     * Retorno de sucesso sem mensagem.
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, null, data);
    }

    /**
     * Retorno de sucesso com mensagem personalizada.
     */
    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    /**
     * Retorno de erro com mensagem e sem payload.
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }

    /**
     * Retorno de erro com mensagem e payload opcional.
     */
    public static <T> ApiResponse<T> error(String message, T data) {
        return new ApiResponse<>(false, message, data);
    }

    // ────────────────────────────── Getters / Setters ──────────────────────────────

    // ────────────────────────────── Utilitário ──────────────────────────────

    @Override
    public String toString() {
        return "ApiResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", data=" + (data != null ? data.toString() : "null") +
                ", timestamp=" + timestamp +
                '}';
    }
}
