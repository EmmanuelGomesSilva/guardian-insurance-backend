package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.SinistroRequestDTO;
import br.com.emmanuel.guardian.dto.SinistroResponseDTO;

import java.util.List;

public interface SinistroService {

    SinistroResponseDTO criar(SinistroRequestDTO dto);
    List<SinistroResponseDTO> listar();
    SinistroResponseDTO atualizar(Long id, SinistroRequestDTO dto);
    void deletar(Long id);
}
