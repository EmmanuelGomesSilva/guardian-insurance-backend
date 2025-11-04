package br.com.emmanuel.guardian.service;

import br.com.emmanuel.guardian.dto.PagamentoRequestDTO;
import br.com.emmanuel.guardian.dto.PagamentoResponseDTO;
import br.com.emmanuel.guardian.enums.StatusApolice;
import br.com.emmanuel.guardian.enums.StatusPagamento;
import br.com.emmanuel.guardian.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.guardian.exception.RegraNegocioException;
import br.com.emmanuel.guardian.model.Apolice;
import br.com.emmanuel.guardian.model.Pagamento;
import br.com.emmanuel.guardian.repository.ApoliceRepository;
import br.com.emmanuel.guardian.repository.PagamentoRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.DataTruncation;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class PagamentoServiceImpl implements PagamentoService{
    private final PagamentoRepository pagamentoRepository;
    private final ApoliceRepository apoliceRepository;

    @Override
    public PagamentoResponseDTO criar(PagamentoRequestDTO dto) {
        log.info("Criando pagamento para a apólice ID {}", dto.getApoliceId());
        BigDecimal valor = dto.getValor();
        Apolice apolice = apoliceRepository.findById(dto.getApoliceId())
                .orElseThrow(() -> {
                    log.warn("Apólice ID {} não encontrada", dto.getApoliceId());
                    return new RecursoNaoEncontradoException("Apólice não encontrada com o ID informado");
                });

        if (apolice.getStatusApolice() == StatusApolice.CANCELADA || apolice.getStatusApolice() == StatusApolice.EXPIRADA){
            log.warn("Tentativa de pagamento em apólice cancelada ou expirada: ID {}", apolice.getId(), apolice.getStatusApolice());
            throw new RegraNegocioException("O pagamento não pode ser registrado para uma apólice cancelada ou expirada.");

        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
            log.warn("Valor inválido informado para pagamento: {}", valor);
            throw new RegraNegocioException("O valor do pagamento deve ser maior que zero.");

        }

        boolean pagamentoDuplicado = pagamentoRepository.existsByApoliceIdAndData(dto.getApoliceId(), dto.getData());
        if (pagamentoDuplicado){
            log.warn("Pagamento duplicado detectado para apólice {} na data {}", dto.getApoliceId(), dto.getData());
            throw new RegraNegocioException("Pagamento duplicado para essa data");
        }

        Pagamento pagamento = new Pagamento();

        pagamento.setApolice(apolice);
        pagamento.setValor(dto.getValor());
        pagamento.setData(dto.getData());
        pagamento.setStatus(StatusPagamento.PENDENTE);

        Pagamento salvo = pagamentoRepository.save(pagamento);
        log.info("Pagamento criado. ID: {}, valor: {}", salvo.getId(), salvo.getValor());

        return new PagamentoResponseDTO(salvo);
    }

    @Override
    public List<PagamentoResponseDTO> listar() {
        log.info("Buscando todos os pagamentos cadastrados...");
        List<Pagamento> pagamentos = pagamentoRepository.findAll();
        List<PagamentoResponseDTO> responseList = new ArrayList<>();

        for (Pagamento p: pagamentos){
            responseList.add(new PagamentoResponseDTO(p));
        }
        log.info("Total de pagamentos encontrados: {}", pagamentos.size());
        return  responseList;
    }

    @Override
    public PagamentoResponseDTO atualizar(Long id, PagamentoRequestDTO dto) {
        log.info("Atualizando pagamento ID {}", id);
        Pagamento existente = pagamentoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Pagamento ID {} não encontrado para atualização", id);
                    return new RecursoNaoEncontradoException("Pagamento não encontrado");
                });

        existente.setValor(dto.getValor());
        existente.setData(dto.getData());
        existente.setStatus(dto.getStatus());

        Pagamento salvo = pagamentoRepository.save(existente);
        log.info("Pagamento ID {} atualizado com sucesso", salvo.getId());
        return new PagamentoResponseDTO(salvo);
    }

    @Override
    public void deletar(Long id) {
        log.info("Deletando pagamento ID {}", id);
        Pagamento existente = pagamentoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Tentativa de deletar pagamento inexistente: ID {}", id);
                    return new RecursoNaoEncontradoException("Pagamento não encontrado");
                });

        pagamentoRepository.delete(existente);
        log.info("Pagamento ID {} deletado com sucesso", id);

    }
}
