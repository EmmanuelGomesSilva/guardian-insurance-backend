package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusPagamento;

import br.com.emmanuel.guardian.model.Pagamento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagamentoResponseDTO {

    private Long id;
    private BigDecimal valor;
    private LocalDateTime data;
    private StatusPagamento status;

    public PagamentoResponseDTO(Pagamento pagamento){
        this.id = pagamento.getId();;
        this.valor = pagamento.getValor();
        this.data = pagamento.getData();
        this.status = pagamento.getStatus();
    }
}
