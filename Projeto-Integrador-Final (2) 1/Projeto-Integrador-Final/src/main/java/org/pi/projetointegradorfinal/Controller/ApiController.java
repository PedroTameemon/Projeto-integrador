// src/main/java/org/pi/projetointegradorfinal/Controller/ApiController.java
package org.pi.projetointegradorfinal.Controller;

import org.pi.projetointegradorfinal.dto.ApiResponse;
import org.pi.projetointegradorfinal.dto.ServidorDto;
import org.pi.projetointegradorfinal.Service.ServidorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api") // Caminho base
public class ApiController {

    private final Logger logger = LoggerFactory.getLogger(ApiController.class);
    private final ServidorService servidorService;

    public ApiController(ServidorService servidorService) {
        this.servidorService = servidorService;
    }

    //  Endpoint público
    @GetMapping("/public/home")
    @Cacheable("publicHome")
    public ResponseEntity<ApiResponse<String>> home() {
        logger.info("GET /api/public/home");
        return ResponseEntity.ok(ApiResponse.ok("Página pública do sistema"));
    }

    // Endpoint para usuários e administradores
    @GetMapping("/user/servidores")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<ApiResponse<List<ServidorDto>>> listarServidores(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {

        logger.info("GET /api/user/servidores page={} size={}", page, size);

        List<ServidorDto> dtos = servidorService.listarServidores().stream()
                .map(s -> new ServidorDto(s.getId(), s.getNome(), s.getIp(),
                        s.getSistemaOperacional(), s.getLocalizacao()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.ok(dtos));
    }

    // Painel usuário comum
    @GetMapping("/user/painel")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<String>> userPainel() {
        logger.info("GET /api/user/painel");
        return ResponseEntity.ok(ApiResponse.ok("Área do usuário"));
    }

    // ✅ Painel administrador
    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> adminPainel() {
        logger.info("GET /api/admin/dashboard");
        return ResponseEntity.ok(ApiResponse.ok("Área do administrador"));
    }
}
