package org.pi.projetointegradorfinal.Repository;

import org.pi.projetointegradorfinal.Entity.Servidor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ServidorRepository extends JpaRepository<Servidor, Long> {

    @EntityGraph(attributePaths = {"eventos", "vulnerabilidades", "serverMetrics"})
    List<Servidor> findAll();

    Optional<Servidor> findByNome(String nome);

    Optional<Servidor> findByIp(String ip);

    // Se você tem ativo boolean:
    List<Servidor> findByAtivo(boolean ativo);
    Page<Servidor> findByAtivo(boolean ativo, Pageable pageable);

    // Se adicionou ultimaVerificacao no entity:
    List<Servidor> findByUltimaVerificacaoBefore(Instant limite);

    @Query("SELECT s FROM Servidor s WHERE s.ativo = true")
    List<Servidor> findServidoresAtivos();

    @Query("SELECT s FROM Servidor s LEFT JOIN FETCH s.eventos WHERE s.id = :id")
    Optional<Servidor> findByIdWithEventos(@Param("id") Long id);
}
