package br.com.emmanuel.guardian.repository;

import br.com.emmanuel.guardian.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    boolean existsByApoliceIdAndData(Long id, LocalDateTime data);
}
