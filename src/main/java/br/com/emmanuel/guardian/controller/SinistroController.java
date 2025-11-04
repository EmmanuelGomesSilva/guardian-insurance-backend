package br.com.emmanuel.guardian.controller;

import br.com.emmanuel.guardian.dto.SinistroRequestDTO;
import br.com.emmanuel.guardian.dto.SinistroResponseDTO;
import br.com.emmanuel.guardian.service.SinistroServiceImpl;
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
@RequestMapping("/sinistros")
@Tag(name = "Sinistros", description = "Endpoints para gerenciar sinistros vinculado a apólices")
public class SinistroController {
    private final SinistroServiceImpl service;

    @Operation(summary = "Registrar novo sinsitro", description = "Cria um novo sinistro vinculado a uma apólice ativa.")
    @PostMapping
    public ResponseEntity<SinistroResponseDTO> criarSinistros(@RequestBody @Valid SinistroRequestDTO dto){
        log.info("Requisição recebida para criar sinistro {}", dto);
        SinistroResponseDTO response = service.criar(dto);
        log.info("Sinistro ID {} criado com sucesso", response.getId());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar todo os sinistros", description = "Retorna uma lista de todos os sinistros registrados no sistema")
    @GetMapping
    public ResponseEntity<List<SinistroResponseDTO>> listarSinistros(){
        log.info("Requisição recebida para listar sinistros");
        List<SinistroResponseDTO> responseList = service.listar();
        log.info("Total de sinistro(s) encontrado(s) {}", responseList.size());
        return ResponseEntity.ok(responseList);
    }

    @Operation(summary = "Atualizar sinistro", description = "Atualiza as informações de um sinistro existente.")
    @PutMapping("/{id}")
    public ResponseEntity<SinistroResponseDTO> atualizarSinistros(@PathVariable Long id, @RequestBody @Valid SinistroRequestDTO dto){
        log.info("Requisição recebida para atualizar sinistro ID {}", id);
        SinistroResponseDTO response = service.atualizar(id,dto);
        log.info("Sinistro ID {} atualizado com sucesso", id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar um sinistro", description = "Remove um sinistro do sistema com base no ID informado")
    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deletarSinistro(@PathVariable Long id){
        log.info("Requisição para deletar sinistro ID {}", id);
        service.deletar(id);
        log.info("Sinistro ID {} removido com sucesso.", id);
        return ResponseEntity.noContent().build();
    }

}
