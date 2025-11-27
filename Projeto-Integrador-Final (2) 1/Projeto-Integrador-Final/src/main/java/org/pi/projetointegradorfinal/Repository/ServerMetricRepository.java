package org.pi.projetointegradorfinal.Repository;

import org.pi.projetointegradorfinal.Entity.ServerMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.List;

public interface ServerMetricRepository extends JpaRepository<ServerMetric, Long> {
    List<ServerMetric> findByServidorIdOrderByTimestampDesc(Long servidorId);
    List<ServerMetric> findByServidorIdAndTimestampBetween(Long servidorId, Instant start, Instant end);
}
