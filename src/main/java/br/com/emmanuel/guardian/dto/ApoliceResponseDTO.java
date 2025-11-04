package br.com.emmanuel.guardian.dto;

import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.enums.TipoSeguro;
import br.com.emmanuel.guardian.model.Apolice;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApoliceResponseDTO {

    private Long id;
    private TipoSeguro tipo;
    private BigDecimal valorSegurado;
    private BigDecimal franquia;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private StatusApolice statusApolice;
    private ClienteDTO cliente; // mostrar dados do cliente no retorno


    public ApoliceResponseDTO(Apolice apolice){
        this.id = apolice.getId();
        this.tipo = apolice.getTipo();
        this.valorSegurado = apolice.getValorSegurado();
        this.franquia = apolice.getFranquia();
        this.dataInicio = apolice.getDataInicio();
        this.dataFim = apolice.getDataFim();
        this.statusApolice = apolice.getStatusApolice();
        this.cliente = new ClienteDTO(apolice.getId());
    }

}
