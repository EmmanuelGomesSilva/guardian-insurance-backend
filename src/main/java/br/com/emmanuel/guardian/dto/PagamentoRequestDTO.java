package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusPagamento;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagamentoRequestDTO {



    @NotNull(message = "Valor do pagamento é obrigatório.")
    private BigDecimal valor;

    @NotNull(message = "A data do pagamento é obrigatória.")
    private LocalDateTime data;

    @NotNull(message = "O ID da apólice é obrigatório.")
    private Long apoliceId;

    @Enumerated(EnumType.STRING)
    private StatusPagamento status;

}
