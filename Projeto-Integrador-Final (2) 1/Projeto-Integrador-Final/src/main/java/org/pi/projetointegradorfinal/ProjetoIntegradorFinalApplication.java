// src/main/java/org/pi/projetointegradorfinal/ProjetoIntegradorFinalApplication.java
package org.pi.projetointegradorfinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableScheduling
@EnableCaching
@EnableMethodSecurity(prePostEnabled = true) // habilita @PreAuthorize
public class ProjetoIntegradorFinalApplication {

    public static void main(String[] args) {
        System.out.println("Iniciando aplicação...");
        SpringApplication.run(ProjetoIntegradorFinalApplication.class, args);
    }
}
