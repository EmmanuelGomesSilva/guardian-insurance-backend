package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.ClienteRequestDTO;
import br.com.emmanuel.guardian.dto.ClienteResponseDTO;
import br.com.emmanuel.guardian.exception.DuplicidadeDeDadosException;
import br.com.emmanuel.guardian.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.guardian.model.Cliente;
import br.com.emmanuel.guardian.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService{
    private final ClienteRepository repository;

    @Override
    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        log.info("Criando cliente com nome {}", dto.getNome());

        Optional<Cliente> existente = repository.findByCpf(dto.getCpf());

        if (existente.isPresent()){
            throw new DuplicidadeDeDadosException("CPF já cadastrado");
        }

        Cliente cliente = new Cliente();

        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEndereco(dto.getEndereco());

        Cliente salvo = repository.save(cliente);

        log.info("Cliente {} criado com sucesso.", salvo.getNome());
        return new ClienteResponseDTO(salvo);
    }

    @Override
    public List<ClienteResponseDTO> listar() {
        log.info("Buscando todos os clientes cadastrados...");
        List<Cliente> clientes = repository.findAll();
        List<ClienteResponseDTO> responseList = new ArrayList<>();

        for (Cliente c: clientes){
            responseList.add(new ClienteResponseDTO(c));
        }
        log.info("Cliente(s) encontrado(s) - total: {}", responseList.size());
        return responseList;
    }

    @Override
    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        log.info("Atualizando cliente ID {}", id);
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Cliente ID {} não encontrado para atualização", id);
                    return  new RecursoNaoEncontradoException("Cliente não encontrado");
                });

        existente.setNome(dto.getNome());
        existente.setCpf(dto.getCpf());
        existente.setEmail(dto.getEmail());
        existente.setTelefone(dto.getTelefone());
        existente.setEndereco(dto.getEndereco());

        Cliente salvo = repository.save(existente);

        log.info("Cliente ID {} atualizado com sucesso",salvo.getId());
        return new ClienteResponseDTO(salvo);
    }

    @Override
    public void deletar(Long id) {
        log.info("Deletando cliente ID {}", id);
        Cliente existente = repository.findById(id)
                .orElseThrow(() ->{
                    log.warn("Tentativa de deletar cliente inexistente ID {}", id);
                    return new RecursoNaoEncontradoException("Cliente não encontrado");
                });
        log.info("Cliente ID {} deletado com sucesso" ,id);
        repository.delete(existente);
    }
}
