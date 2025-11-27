package org.pi.projetointegradorfinal.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.time.LocalTime;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Service
@EnableAsync
public class PollingMonitorService {

    private static final Logger log = LoggerFactory.getLogger(PollingMonitorService.class);

    private final SystemMonitorService systemMonitorService;
    private final SimpMessagingTemplate ws;

    private final ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> pollingTask;
    private ScheduledFuture<?> supportCheckTask;

    private volatile boolean temperatureSupported = false;

    @Value("${monitor.poll.interval:5000}")
    private long pollInterval;

    @Value("${monitor.recheck.interval:60000}") // 1 min
    private long recheckInterval;

    public PollingMonitorService(SystemMonitorService systemMonitorService, SimpMessagingTemplate ws) {
        this.systemMonitorService = systemMonitorService;
        this.ws = ws;
        scheduler.setThreadNamePrefix("MonitorScheduler-");
        scheduler.initialize();
    }

    /**
     * Inicia o sistema de monitoramento e agendadores.
     */
    @PostConstruct
    public void initialize() {
        log.info("⏱️ Intervalo de polling configurado: {} ms", pollInterval);
        log.info("🔄 Intervalo de rechecagem de suporte térmico: {} ms", recheckInterval);

        // Inicia verificação inicial
        temperatureSupported = systemMonitorService.isTemperatureSupported();

        if (temperatureSupported) {
            startPolling();
        } else {
            log.warn("🚫 Coleta de temperatura desativada: sistema não suporta leitura térmica.");
        }

        // Tarefa que verifica periodicamente se o suporte mudou
        supportCheckTask = scheduler.schedule(this::checkTemperatureSupport,
                new PeriodicTrigger(recheckInterval, TimeUnit.MILLISECONDS));
    }

    /**
     * Verifica se o suporte à temperatura mudou e reativa ou desativa o polling conforme necessário.
     */
    private void checkTemperatureSupport() {
        try {
            boolean currentSupport = systemMonitorService.isTemperatureSupported();

            if (currentSupport && !temperatureSupported) {
                log.info("✅ Suporte à temperatura detectado! Ativando coleta periódica...");
                temperatureSupported = true;
                startPolling();

            } else if (!currentSupport && temperatureSupported) {
                log.warn("🚫 Suporte à temperatura removido. Desativando coleta periódica...");
                temperatureSupported = false;
                stopPolling();
            }

        } catch (Exception e) {
            log.error("❌ Erro ao verificar suporte à temperatura: {}", e.getMessage());
        }
    }

    /**
     * Inicia o agendador de coleta.
     */
    private synchronized void startPolling() {
        if (pollingTask != null && !pollingTask.isCancelled()) {
            return; // já está ativo
        }

        pollingTask = scheduler.schedule(this::pollAndPush,
                new PeriodicTrigger(pollInterval, TimeUnit.MILLISECONDS));
        log.info("🟢 Agendador de coleta iniciado (intervalo: {} ms)", pollInterval);
    }

    /**
     * Interrompe o agendador de coleta.
     */
    private synchronized void stopPolling() {
        if (pollingTask != null && !pollingTask.isCancelled()) {
            pollingTask.cancel(true);
            pollingTask = null;
            log.info("🛑 Agendador de coleta interrompido.");
        }
    }

    /**
     * Executa a coleta e o envio das métricas.
     */
    public void pollAndPush() {
        try {
            log.info("Executando coleta de métricas no horário: {}", LocalTime.now());
            log.debug("Iniciando coleta de métricas do sistema...");

            var metrics = systemMonitorService.collectLocalMetrics();

            if (metrics == null) {
                log.warn("⚠️ Nenhuma métrica retornada pela coleta.");
                return;
            }

            ws.convertAndSend("/topic/metrics/local", metrics);
            log.debug("✅ Métricas enviadas com sucesso via WebSocket.");

        } catch (Exception e) {
            log.error("❌ Erro ao coletar/enviar métricas: {}", e.getMessage(), e);
        }
    }

    /**
     * Finaliza os agendadores ao encerrar a aplicação.
     */
    @PreDestroy
    public void shutdown() {
        stopPolling();

        if (supportCheckTask != null && !supportCheckTask.isCancelled()) {
            supportCheckTask.cancel(true);
        }

        scheduler.shutdown();
        log.info("🧹 Todos os agendadores foram finalizados com segurança.");
    }
}
