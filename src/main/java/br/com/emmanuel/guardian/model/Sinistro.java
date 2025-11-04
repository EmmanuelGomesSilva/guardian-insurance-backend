package br.com.emmanuel.guardian.model;

import br.com.emmanuel.guardian.enums.StatusSinistro;
import br.com.emmanuel.guardian.enums.TipoSinistro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "sinistro")
public class Sinistro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoSinistro tipoSinistro;

    private BigDecimal valorDano;

    @Column(name = "data_sinistro")
    private LocalDateTime data;

    @Column(nullable = false)
    private StatusSinistro status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apolice_id")
    private Apolice apolice;
}
