package br.com.emmanuel.guardian.controller;

import br.com.emmanuel.guardian.dto.ApoliceRequestDTO;
import br.com.emmanuel.guardian.dto.ApoliceResponseDTO;
import br.com.emmanuel.guardian.service.ApoliceServiceImpl;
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
@RequestMapping("/apolices")
@Tag(name = "Apolices", description = "Endpoints para gerenciamento de apólices")
public class ApoliceController {
    private final ApoliceServiceImpl service;

    @Operation(summary = "Registrar nova apólice", description = "Cria uma nova apólice")
    @PostMapping
    public ResponseEntity<ApoliceResponseDTO> criarApolice(@RequestBody @Valid ApoliceRequestDTO dto){
        log.info("Requisição recebida para criar apólice {}", dto);
        ApoliceResponseDTO response = service.criar(dto);
        log.info("Apólice ID {} criada com sucesso ", response.getId());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar todas as apólices", description = "Retornar uma lista de todas as apólices cadastradas no sistema")
    @GetMapping
    public ResponseEntity<List<ApoliceResponseDTO>> listarApolices(){
        log.info("Requisição recebida para listar apólices");
        List<ApoliceResponseDTO> responseList = service.listar();
        log.info("Total de apólice(s) encontrada(s) {}", responseList.size());
        return ResponseEntity.ok(responseList);
    }

    @Operation(summary = "Atualizar uma apólice", description = "Atualiza as informações de uma apólice existente")
    @PutMapping("/{id}")
    public ResponseEntity<ApoliceResponseDTO> atualizarApolice(@PathVariable Long id,@RequestBody @Valid ApoliceRequestDTO dto){
        log.info("Requisição recebida para atualizar apólice ID {}", id);
        ApoliceResponseDTO response = service.atualizar(id,dto);
        log.info("Apólice ID {} atualizada com sucesso", id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar uma apólice", description = "Remove um apólice do sistema com base no ID informado.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarApolice(@PathVariable Long id){
        log.info("Requisição para deletar apólice ID {}", id);
        service.deletar(id);
        log.info("Apólice ID {} removida com sucesso.", id);
        return ResponseEntity.noContent().build();
    }
}
