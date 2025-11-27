package org.pi.projetointegradorfinal.Service;

import org.pi.projetointegradorfinal.dto.SystemMetricsDto;
import org.springframework.stereotype.Service;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.software.os.OperatingSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Instant;

@Service
public class SystemMonitorService {

    private static final Logger log = LoggerFactory.getLogger(SystemMonitorService.class);

    private final SystemInfo systemInfo;
    private long[] prevSystemCpuTicks;

    public SystemMonitorService(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
        this.prevSystemCpuTicks = new long[CentralProcessor.TickType.values().length];
    }

    public synchronized SystemMetricsDto collectLocalMetrics() {
        try {
            log.debug("🔍 Coletando métricas do sistema...");

            OperatingSystem os = systemInfo.getOperatingSystem();
            var hardware = systemInfo.getHardware();
            CentralProcessor cpu = hardware.getProcessor();
            GlobalMemory memory = hardware.getMemory();

            long[] currentSystemCpuTicks = cpu.getSystemCpuLoadTicks();
            double systemCpuLoad = cpu.getSystemCpuLoadBetweenTicks(prevSystemCpuTicks) * 100.0;
            prevSystemCpuTicks = currentSystemCpuTicks;

            long totalMemory = memory.getTotal();
            long freeMemory = memory.getAvailable();
            long usedMemory = totalMemory - freeMemory;

            // Métricas adicionais
            double processCpuLoad = os.getProcess(os.getProcessId()).getProcessCpuLoadCumulative() * 100.0;
            double temperature = hardware.getSensors().getCpuTemperature();

            SystemMetricsDto dto = new SystemMetricsDto();
            dto.setHostname(os.getNetworkParams().getHostName());
            dto.setOs(os.getFamily());
            dto.setOsVersion(os.getVersionInfo().getVersion());
            dto.setArch(System.getProperty("os.arch"));
            dto.setCpuLoadPct(round(systemCpuLoad));
            dto.setProcessCpuPct(round(processCpuLoad));
            dto.setCpuTemperature(round(temperature));
            dto.setTotalMemoryBytes(totalMemory);
            dto.setFreeMemoryBytes(freeMemory);
            dto.setUsedMemoryBytes(usedMemory);
            dto.setUptimeSeconds(os.getSystemUptime());
            dto.setTimestamp(Instant.now());

            log.debug("✅ Coleta concluída: CPU {}%, Memória usada {} MB", dto.getCpuLoadPct(), usedMemory / (1024 * 1024));

            return dto;
        } catch (Exception e) {
            log.error("❌ Falha ao coletar métricas: {}", e.getMessage(), e);
            return SystemMetricsDto.empty();
        }
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public boolean isTemperatureSupported() {
        try {
            // Implementação mínima:
            // Verifica se há sensor ou comando disponível para leitura
            return checkTemperatureSensorAvailable();
        } catch (Exception e) {
            return false;
        }
    }

    // Exemplo de checagem real ou simulada
    private boolean checkTemperatureSensorAvailable() {
        // Poderia checar a existência de um arquivo, comando ou API de leitura.
        // Exemplo fictício:
        return new java.io.File("/sys/class/thermal/thermal_zone0/temp").exists();
    }

}
