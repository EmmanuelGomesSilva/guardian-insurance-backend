package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.ApoliceRequestDTO;
import br.com.emmanuel.guardian.dto.ApoliceResponseDTO;
import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.guardian.model.Apolice;
import br.com.emmanuel.guardian.model.Cliente;
import br.com.emmanuel.guardian.repository.ApoliceRepository;
import br.com.emmanuel.guardian.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class ApoliceServiceImpl implements ApoliceService {
    private final ApoliceRepository repository;
    private final ClienteRepository clienteRepository;

    @Override
    public ApoliceResponseDTO criar(ApoliceRequestDTO dto) {
        log.info("Criando apólice para o cliente ID {}", dto.getClienteId());
        Apolice apolice = new Apolice();

        apolice.setTipo(dto.getTipo());
        apolice.setValorSegurado(dto.getValorSegurado());
        apolice.setFranquia(dto.getFranquia());
        apolice.setDataInicio(dto.getDataInicio());
        apolice.setDataFim(dto.getDataFim());
        apolice.setStatusApolice(
                dto.getStatusApolice() != null ? dto.getStatusApolice() : StatusApolice.ATIVA);

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> {
                    log.warn("Cliente ID {} não encontrado ao tentar criar apólice", dto.getClienteId());
                    return new RecursoNaoEncontradoException("Cliente informado não existe");
                });
        apolice.setCliente(cliente);

        Apolice salva = repository.save(apolice);
        log.info("Apólice ID {} criada com sucesso", salva.getId() );

        return new ApoliceResponseDTO(salva);
    }

    @Override
    public List<ApoliceResponseDTO> listar() {
        log.info("Buscando todas as apólices cadastradas...");
        List<Apolice> apolices = repository.findAll();
        List<ApoliceResponseDTO> responseList = new ArrayList<>();

        for (Apolice a: apolices){
            responseList.add(new ApoliceResponseDTO(a));
        }
        log.info("Apólice(s) encontrada(s) - total: {}", responseList.size());
        return responseList;

    }

    @Override
    public ApoliceResponseDTO atualizar(Long id, ApoliceRequestDTO dto) {
        log.info("Atualizando apólice ID {}", id);

        Apolice existente = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Apólice ID {} não encontrada para atualização", id );
                    return new RecursoNaoEncontradoException("Apólice não encontrada");
                });

        existente.setTipo(dto.getTipo());
        existente.setValorSegurado(dto.getValorSegurado());
        existente.setFranquia(dto.getFranquia());
        existente.setDataInicio(dto.getDataInicio());
        existente.setDataFim(dto.getDataFim());
        existente.setStatusApolice(dto.getStatusApolice());

        Apolice salva = repository.save(existente);
        log.info("Apólice ID {} salva com sucesso.", salva.getId());

        return new ApoliceResponseDTO(salva);
    }

    @Override
    public void deletar(Long id) {
        log.info("Deletando apólice ID {}", id);
        Apolice existente = repository.findById(id)
                .orElseThrow(() ->{
                    log.warn("Tentativa de deletar apólice inexistente ID {}", id);
                    return new RecursoNaoEncontradoException("Apólice não encontrada");
                });
        repository.delete(existente);
        log.info("Apólice ID {} deletada com sucesso", id);

    }
}
