package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.enums.TipoSeguro;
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
public class ApoliceRequestDTO {


    private TipoSeguro tipo;

    private BigDecimal valorSegurado;

    private BigDecimal franquia;

    private LocalDateTime dataInicio;

    private LocalDateTime dataFim;

    private StatusApolice statusApolice;

    @NotNull(message = "Cliente é orbigatório")
    private Long clienteId;

}
