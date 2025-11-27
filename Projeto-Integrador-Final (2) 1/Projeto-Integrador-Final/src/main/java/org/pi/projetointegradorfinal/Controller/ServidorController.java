// src/main/java/org/pi/projetointegradorfinal/Controller/ServidorController.java
package org.pi.projetointegradorfinal.Controller;

import org.pi.projetointegradorfinal.Entity.Servidor;
import org.pi.projetointegradorfinal.Service.ResourceNotFoundException;
import org.pi.projetointegradorfinal.Service.ServidorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/servidores")
public class ServidorController {

    private final ServidorService servidorService;

    public ServidorController(ServidorService servidorService) {
        this.servidorService = servidorService;
    }

    // ✅ Listar todos os servidores
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Servidor>> listarServidores() {
        return ResponseEntity.ok(servidorService.listarServidores());
    }

    // ✅ Salvar servidor
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Servidor> salvarServidor(@RequestBody Servidor servidor) {
        return ResponseEntity.ok(servidorService.salvarServidor(servidor));
    }

    // ✅ Deletar servidor
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletarServidor(@PathVariable Long id) throws ResourceNotFoundException {
        servidorService.deletarServidor(id);
        return ResponseEntity.noContent().build();
    }
}
