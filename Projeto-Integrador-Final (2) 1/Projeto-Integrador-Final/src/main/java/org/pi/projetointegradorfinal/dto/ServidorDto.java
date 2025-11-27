package org.pi.projetointegradorfinal.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que representa um servidor monitorado ou cadastrado no sistema.
 * Contém informações básicas de identificação e configuração.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Representa as informações de um servidor monitorado")
public class ServidorDto {

    @Schema(description = "Identificador único do servidor")
    private Long id;

    @Schema(description = "Nome de exibição ou apelido do servidor")
    private String nome;

    @Schema(description = "Endereço IP do servidor")
    private String ip;

    @Schema(description = "Sistema operacional em execução no servidor")
    private String sistemaOperacional;

    @Schema(description = "Localização física ou lógica do servidor")
    private String localizacao;
}
