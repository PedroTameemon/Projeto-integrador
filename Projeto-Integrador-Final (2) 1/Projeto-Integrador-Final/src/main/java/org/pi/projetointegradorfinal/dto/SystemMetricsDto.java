package org.pi.projetointegradorfinal.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO que representa as métricas atuais do sistema monitorado.
 * Inclui dados sobre CPU, memória, disco e informações gerais do host.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Representa as métricas e informações gerais do sistema")
public class SystemMetricsDto {

    @Schema(description = "Nome do host do sistema monitorado")
    private String hostname;

    @Schema(description = "Sistema operacional em execução")
    private String os;

    @Schema(description = "Versão do sistema operacional")
    private String osVersion;

    @Schema(description = "Arquitetura da CPU (ex: x86_64)")
    private String arch;

    @Schema(description = "Percentual total de uso da CPU (0 a 100)")
    private double cpuLoadPct;

    @Schema(description = "Percentual de uso da CPU pelo processo Java (0 a 100)")
    private double processCpuPct;

    @Schema(description = "Memória total do sistema (bytes)")
    private long totalMemoryBytes;

    @Schema(description = "Memória livre do sistema (bytes)")
    private long freeMemoryBytes;

    @Schema(description = "Memória usada (bytes)")
    private long usedMemoryBytes;

    @Schema(description = "Uso percentual de CPU (0–100%)")
    private double cpuUsage;

    @Schema(description = "Uso percentual de memória (0–100%)")
    private double memoryUsage;

    @Schema(description = "Uso percentual de disco (0–100%)")
    private double diskUsage;

    @Schema(description = "Quantidade de segundos desde a inicialização do sistema")
    private Long uptimeSeconds;

    @Schema(description = "Número total de processos em execução")
    private Integer processCount;

    @Schema(description = "Número total de threads ativas")
    private Integer threadCount;

    @Schema(description = "Temperatura atual da CPU (em graus Celsius)")
    private Double cpuTemperature;

    @Schema(description = "Timestamp em UTC no momento da coleta")
    private Instant timestamp;

    /**
     * Retorna um DTO vazio usado para inicializações seguras.
     */
    public static SystemMetricsDto empty() {
        SystemMetricsDto dto = new SystemMetricsDto();
        dto.setTimestamp(Instant.now());
        return dto;
    }

    public void setUptimeSeconds(long uptimeSeconds) {
        this.uptimeSeconds = uptimeSeconds;
    }

    public void setProcessCount(int processCount) {
        this.processCount = processCount;
    }

    public void setThreadCount(int threadCount) {
        this.threadCount = threadCount;
    }

    public void setCpuTemperature(double cpuTemperature) {
        this.cpuTemperature = cpuTemperature;
    }
}
