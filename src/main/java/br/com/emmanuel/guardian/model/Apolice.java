package br.com.emmanuel.guardian.model;

import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.enums.TipoSeguro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "apolice")
public class Apolice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_seguro", nullable = false)
    private TipoSeguro tipo;

    private BigDecimal valorSegurado;

    private BigDecimal franquia;

    private LocalDateTime dataInicio;

    private LocalDateTime dataFim;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusApolice statusApolice = StatusApolice.ATIVA;

    @OneToMany(mappedBy = "apolice", cascade = CascadeType.ALL)
    private List<Sinistro> sinistros = new ArrayList<>();

    @OneToMany(mappedBy = "apolice", cascade = CascadeType.ALL)
    private List<Pagamento> pagamentos = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
