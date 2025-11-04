package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusSinistro;
import br.com.emmanuel.guardian.enums.TipoSinistro;
import br.com.emmanuel.guardian.model.Sinistro;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SinistroResponseDTO {

    private Long id;
    private TipoSinistro tipoSinistro;
    private BigDecimal valorDano;
    private LocalDateTime data;
    private StatusSinistro status;

    public SinistroResponseDTO(Sinistro sinistro){
        this.id = sinistro.getId();
        this.tipoSinistro = sinistro.getTipoSinistro();
        this.valorDano = sinistro.getValorDano();
        this.data = sinistro.getData();
        this.status = sinistro.getStatus();

    }
}
