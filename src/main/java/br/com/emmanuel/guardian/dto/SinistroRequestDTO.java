package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusSinistro;
import br.com.emmanuel.guardian.enums.TipoSinistro;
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
public class SinistroRequestDTO {

    @Enumerated(EnumType.STRING)
    private TipoSinistro tipoSinistro;

    @NotNull(message = "Valor é obrigatório")
    private BigDecimal valorDano;

    private LocalDateTime data;

    @Enumerated(EnumType.STRING)
    private StatusSinistro status;

    private Long apoliceId;

}
