package org.pi.projetointegradorfinal.Repository;

import org.pi.projetointegradorfinal.Entity.Vulnerabilidade;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VulnerabilidadeRepository extends JpaRepository<Vulnerabilidade, Long> {
    List<Vulnerabilidade> findByServidorId(Long servidorId);
}
