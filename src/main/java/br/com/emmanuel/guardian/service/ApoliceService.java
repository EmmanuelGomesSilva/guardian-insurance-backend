package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.ApoliceRequestDTO;
import br.com.emmanuel.guardian.dto.ApoliceResponseDTO;

import java.util.List;

public interface ApoliceService {

    ApoliceResponseDTO criar(ApoliceRequestDTO dto);
    List<ApoliceResponseDTO> listar();
    ApoliceResponseDTO atualizar(Long id, ApoliceRequestDTO dto);
    void deletar(Long id);

}
