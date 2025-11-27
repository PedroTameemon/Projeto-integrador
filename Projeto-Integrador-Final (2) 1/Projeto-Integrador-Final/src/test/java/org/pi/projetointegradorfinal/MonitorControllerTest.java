package org.pi.projetointegradorfinal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.pi.projetointegradorfinal.Controller.MonitorController;
import org.pi.projetointegradorfinal.Service.SystemMonitorService;
import org.pi.projetointegradorfinal.dto.SystemMetricsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MonitorController.class)
class MonitorControllerTest {

    @Autowired
    private MockMvc mockMvc;


    private SystemMonitorService monitorService;

    @Test
    @DisplayName("Deve retornar métricas locais com sucesso (HTTP 200)")
    void shouldReturnLocalMetricsSuccessfully() throws Exception {
        // Arrange
        SystemMetricsDto dto = new SystemMetricsDto();
        when(monitorService.collectLocalMetrics()).thenReturn(dto);

        // Act & Assert
        mockMvc.perform(get("/api/v1/monitor/local"))
                .andExpect(status().isOk());
    }
}
