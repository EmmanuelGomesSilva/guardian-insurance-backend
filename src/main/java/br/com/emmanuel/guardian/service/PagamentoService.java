package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.PagamentoRequestDTO;
import br.com.emmanuel.guardian.dto.PagamentoResponseDTO;

import java.util.List;

public interface PagamentoService {

    PagamentoResponseDTO criar(PagamentoRequestDTO dto);
    List<PagamentoResponseDTO> listar();
    PagamentoResponseDTO atualizar(Long id, PagamentoRequestDTO dto);
    void deletar(Long id);
}
