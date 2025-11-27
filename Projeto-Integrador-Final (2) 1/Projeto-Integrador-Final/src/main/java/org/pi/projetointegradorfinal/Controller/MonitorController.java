package org.pi.projetointegradorfinal.Controller;

import org.pi.projetointegradorfinal.Service.SystemMonitorService;
import org.pi.projetointegradorfinal.dto.SystemMetricsDto;
import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1/monitor")
public class MonitorController {

    private static final Logger log = LoggerFactory.getLogger(MonitorController.class);

    private final SystemMonitorService monitorService;

    public MonitorController(SystemMonitorService monitorService) {
        this.monitorService = monitorService;
    }

    /**
     * Endpoint responsável por retornar as métricas locais do servidor.
     *
     * @return ResponseEntity contendo as métricas do sistema e status HTTP 200
     */
    @GetMapping("/local")
    public ResponseEntity<ApiResponse<SystemMetricsDto>> getLocalMetrics() {
        try {
            SystemMetricsDto dto = monitorService.collectLocalMetrics();

            log.debug("Métricas coletadas com sucesso: {}", dto);
            return ResponseEntity.ok(ApiResponse.ok(dto));

        } catch (Exception e) {
            log.error("Erro ao coletar métricas do sistema: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                    .body(ApiResponse.error("Falha ao coletar métricas do sistema."));
        }
    }


    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        log.trace("Verificação de integridade do MonitorController executada.");
        return ResponseEntity.ok(ApiResponse.ok("MonitorController ativo e operacional."));
    }
}
