package org.pi.projetointegradorfinal.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import oshi.SystemInfo;

@Configuration
public class SystemInfoConfig {
    @Bean
    /*
     * Bean de configuração que expõe o objeto SystemInfo da biblioteca OSHI,
     * utilizado para capturar métricas do sistema operacional.
     */
    public SystemInfo systemInfo() {
        return new SystemInfo();
    }
}
