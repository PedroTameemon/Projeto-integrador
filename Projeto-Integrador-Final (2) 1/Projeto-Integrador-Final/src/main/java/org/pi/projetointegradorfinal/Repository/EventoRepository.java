package org.pi.projetointegradorfinal.Repository;

import org.pi.projetointegradorfinal.Entity.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByServidorId(Long servidorId);
}
