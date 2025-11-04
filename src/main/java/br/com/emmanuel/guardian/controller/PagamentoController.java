package br.com.emmanuel.guardian.controller;

import br.com.emmanuel.guardian.dto.PagamentoRequestDTO;
import br.com.emmanuel.guardian.dto.PagamentoResponseDTO;
import br.com.emmanuel.guardian.service.PagamentoServiceImpl;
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
@RequestMapping("/pagamentos")
@Tag(name = "Pagamentos", description = "Endpoints para gerenciamento de pagamentos de apólices")
public class PagamentoController {
    private final PagamentoServiceImpl service;

    @Operation(summary = "Registrar um novo pagamento", description = "Cria um novo pagamento vinculado a uma apólice existente")
    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> criarPagamento(@RequestBody @Valid PagamentoRequestDTO dto){
        log.info("Requisição recebida para criar pagamento {}", dto);
        PagamentoResponseDTO response = service.criar(dto);
        log.info("Pagamento criado com sucesso ID {}", response.getId());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar todos os pagamentos", description = "Retorna uma lista de todos os pagamentos cadastrados no sistema")
    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarPagamentos(){
        log.info("Requisição recebida para listar pagamentos");
        List<PagamentoResponseDTO> responseList = service.listar();
        log.info("Total de pagamento(s) encontrado(s) {}", responseList.size());
        return ResponseEntity.ok(responseList);
    }

    @Operation(summary = "Atualizar um pagamento", description = "Atualiza as informações de um pagamento existente")
    @PutMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> atualizarPagamento(@PathVariable Long id, @RequestBody @Valid PagamentoRequestDTO dto){
        log.info("Requisição recebida para atualizar pagamento ID {}", id);
        PagamentoResponseDTO response = service.atualizar(id,dto);
        log.info("Pagamento ID {} atualizado com sucesso", id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar um pagamento", description = "Remove um pagamento do sistema com base no ID informado")
    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deletarPagamento(@PathVariable Long id){
        log.info("Requisição para deletar pagamento ID {}", id);
        service.deletar(id);
        log.info("Pagamento ID {} removido com sucesso.", id);
        return ResponseEntity.noContent().build();
    }

}
