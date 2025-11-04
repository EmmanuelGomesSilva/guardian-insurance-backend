package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.ClienteRequestDTO;
import br.com.emmanuel.guardian.dto.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {

    ClienteResponseDTO criar(ClienteRequestDTO dto);
    List<ClienteResponseDTO> listar();
    ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto);
    void deletar(Long id);
}
