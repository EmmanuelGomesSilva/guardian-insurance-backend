package br.com.emmanuel.guardian.repository;

import br.com.emmanuel.guardian.model.Sinistro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface SinistroRepository extends JpaRepository<Sinistro,Long> {
    boolean existsByApoliceIdAndData(Long apoliceId, LocalDateTime data);
}
