package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.SinistroRequestDTO;
import br.com.emmanuel.guardian.dto.SinistroResponseDTO;
import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.enums.StatusSinistro;
import br.com.emmanuel.guardian.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.guardian.exception.RegraNegocioException;
import br.com.emmanuel.guardian.model.Apolice;
import br.com.emmanuel.guardian.model.Sinistro;
import br.com.emmanuel.guardian.repository.ApoliceRepository;
import br.com.emmanuel.guardian.repository.SinistroRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.patterns.DeclareTypeErrorOrWarning;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class SinistroServiceImpl implements SinistroService {
    private final SinistroRepository sinistroRepository;
    private final ApoliceRepository apoliceRepository;

    @Override
    public SinistroResponseDTO criar(SinistroRequestDTO dto) {
        log.info("Criando sinistro para apólice ID {}", dto.getApoliceId());
        Apolice apolice = apoliceRepository.findById(dto.getApoliceId())
                .orElseThrow(() -> {
                    log.warn("Apólice ID {} não encontrada", dto.getApoliceId());
                    return new RecursoNaoEncontradoException("Apólice não encontrada com o ID informado.");
                });

        if (apolice.getStatusApolice() == StatusApolice.CANCELADA || apolice.getStatusApolice() == StatusApolice.EXPIRADA) {
            log.warn("Não tem como criar sinistro com apólice cancelada ou expirada - status:  {}", dto.getStatus());
            throw new RegraNegocioException("Não é possível registrar sinistro para uma apólice cancelada ou expirada.");

        }

        boolean sinistroDuplicado = sinistroRepository.existsByApoliceIdAndData(dto.getApoliceId(), dto.getData());

        if (sinistroDuplicado) {
            log.warn("Sinistro duplicado detectado para apólice ID {} na data {}", dto.getApoliceId(), dto.getData());
            throw new RegraNegocioException("Já existe um sinistro registrado para essa apólice nessa data.");
        }
        Sinistro sinistro = new Sinistro();

        sinistro.setApolice(apolice);
        sinistro.setTipoSinistro(dto.getTipoSinistro());
        sinistro.setValorDano(dto.getValorDano());
        sinistro.setData(dto.getData());
        sinistro.setStatus(StatusSinistro.ABERTO);

        Sinistro salvo = sinistroRepository.save(sinistro);
        log.info("Sinistro criado com sucesso. ID: {}, Apólice ID: {}", salvo.getId(), apolice.getId());

        return new SinistroResponseDTO(salvo);
    }

    @Override
    public List<SinistroResponseDTO> listar() {
        log.info("Buscando todos os sinistros cadastrados...");
        List<Sinistro> sinistros = sinistroRepository.findAll();
        List<SinistroResponseDTO> responseList = new ArrayList<>();

        for (Sinistro s : sinistros) {
            responseList.add(new SinistroResponseDTO(s));
        }
        log.info("Total de sinistros cadastrados {}", responseList.size());
        return responseList;
    }

    @Override
    public SinistroResponseDTO atualizar(Long id, SinistroRequestDTO dto) {
        log.info("Atualizando sinistro ID {}", id);
        Sinistro existente = sinistroRepository.findById(id)
                .orElseThrow(() -> {
                            log.warn("Sinistro ID {} não encontrado para atualização", id);
                            return new RecursoNaoEncontradoException("Sinistro não encontrado");
                        });

                        existente.setTipoSinistro(dto.getTipoSinistro());
        existente.setValorDano(dto.getValorDano());
        existente.setData(dto.getData());
        existente.setStatus(dto.getStatus());

        Sinistro salvo = sinistroRepository.save(existente);
        log.info("Sinistro ID {} atualizado com sucesso", salvo.getId());

        return new SinistroResponseDTO(salvo);
    }

    @Override
    public void deletar(Long id) {
        log.info("Deletando sinistro ID {}", id);
        Sinistro existente = sinistroRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Sinistro ID {} não encontrado para exclusão", id);
                    return new RecursoNaoEncontradoException("Sinistro não encontrado");
                });
        sinistroRepository.delete(existente);
        log.info("Sinistro ID {} deletado com sucesso", id);

    }
}
