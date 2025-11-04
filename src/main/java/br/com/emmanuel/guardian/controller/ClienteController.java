package br.com.emmanuel.guardian.controller;

import br.com.emmanuel.guardian.dto.ClienteRequestDTO;
import br.com.emmanuel.guardian.dto.ClienteResponseDTO;
import br.com.emmanuel.guardian.service.ClienteServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Endpoints para gerenciamento de clientes")
public class ClienteController {
    private final ClienteServiceImpl service;

    @Operation(summary = "Registrar novo cliente", description = "Cria um novo cliente no banco de dados.")
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> criarCliente(@RequestBody @Valid ClienteRequestDTO dto){
        log.info("Requisição recebida para criar cliente {}", dto);
        ClienteResponseDTO response = service.criar(dto);
        log.info("Cliente ID {} criado com sucesso.", response.getId());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar todos os clientes cadastrados", description = "Retorna uma lista  de todos os clientes cadastrados no sistema.")
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes(){
        log.info("Requisição recebida para listar clientes");
        List<ClienteResponseDTO> responseList = service.listar();
        log.info("Total de cliente(s) encontrado(s) {}", responseList.size());
        return ResponseEntity.ok(responseList);
    }

    @Operation(summary = "Atualizar um cliente", description = "Atualiza as informações de um cliente existente")
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizarCliente(@PathVariable Long id, @RequestBody @Valid ClienteRequestDTO dto){
        log.info("Requisição recebida para atualizar cliente ID {}", id);
        ClienteResponseDTO response = service.atualizar(id,dto);
        log.info("Cliente ID {} atualizado(a) com sucesso", id);
        return ResponseEntity.ok(response);

    }

    @Operation(summary = "Deletar um cliente", description = "Deleta um cliente do sistema com base no ID informado.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id){
        log.info("Requisição para deletar cliente ID {}", id);
        service.deletar(id);
        log.info("Cliente ID {} removido(a) com sucesso.", id);
        return ResponseEntity.noContent().build();
    }
}
