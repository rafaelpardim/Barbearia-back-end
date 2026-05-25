package com.barbearia.api.service;

import com.barbearia.api.dto.AgendamentoRequest;
import com.barbearia.api.dto.AgendamentoResponse;
import com.barbearia.api.dto.ReagendamentoRequest;
import com.barbearia.api.entity.Agendamento;
import com.barbearia.api.entity.Barbeiro;
import com.barbearia.api.entity.Cliente;
import com.barbearia.api.entity.Servico;
import com.barbearia.api.enums.StatusAgendamento;
import com.barbearia.api.exception.RegraNegocioException;
import com.barbearia.api.repository.AgendamentoRepository;
import com.barbearia.api.repository.BarbeiroRepository;
import com.barbearia.api.repository.ClienteRepository;
import com.barbearia.api.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;
    private final ServicoRepository servicoRepository;

    public AgendamentoResponse criar(AgendamentoRequest req) {
        Cliente cliente = clienteRepository.findById(req.clienteId())
                .orElseThrow(() -> new RegraNegocioException("Cliente não encontrado"));

        Barbeiro barbeiro = barbeiroRepository.findById(req.barbeiroId())
                .orElseThrow(() -> new RegraNegocioException("Barbeiro não encontrado"));

        Servico servico = servicoRepository.findById(req.servicoId())
                .orElseThrow(() -> new RegraNegocioException("Serviço não encontrado"));

        boolean ocupado = agendamentoRepository
                .existsByBarbeiroIdAndDataAgendamentoAndHoraInicioAndStatusNot(
                        req.barbeiroId(),
                        req.dataAgendamento(),
                        req.horaInicio(),
                        StatusAgendamento.CANCELADO
                );

        if (ocupado) {
            throw new RegraNegocioException("Horário indisponível para este barbeiro");
        }

        Agendamento agendamento = Agendamento.builder()
                .cliente(cliente)
                .barbeiro(barbeiro)
                .servico(servico)
                .dataAgendamento(req.dataAgendamento())
                .horaInicio(req.horaInicio())
                .horaFim(req.horaInicio().plusMinutes(servico.getDuracaoMinutos()))
                .status(StatusAgendamento.AGENDADO)
                .observacao(req.observacao())
                .build();

        return toResponse(agendamentoRepository.save(agendamento));
    }

    public List<AgendamentoResponse> listarPorData(LocalDate data) {
        return agendamentoRepository.findByDataAgendamento(data)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AgendamentoResponse> listarPorCliente(Long clienteId) {
        return agendamentoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AgendamentoResponse> agendaBarbeiro(Long barbeiroId, LocalDate data) {
        return agendamentoRepository.findByBarbeiroIdAndDataAgendamento(barbeiroId, data)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AgendamentoResponse alterarStatus(Long id, StatusAgendamento status) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Agendamento não encontrado"));

        agendamento.setStatus(status);

        return toResponse(agendamentoRepository.save(agendamento));
    }

    public void cancelar(Long id) {
        alterarStatus(id, StatusAgendamento.CANCELADO);
    }

    public AgendamentoResponse reagendar(Long id, ReagendamentoRequest req) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Agendamento não encontrado"));

        boolean ocupado = agendamentoRepository
                .existsByBarbeiroIdAndDataAgendamentoAndHoraInicioAndStatusNot(
                        agendamento.getBarbeiro().getId(),
                        req.dataAgendamento(),
                        req.horaInicio(),
                        StatusAgendamento.CANCELADO
                );

        if (ocupado) {
            throw new RegraNegocioException("Horário indisponível para este barbeiro");
        }

        agendamento.setDataAgendamento(req.dataAgendamento());
        agendamento.setHoraInicio(req.horaInicio());
        agendamento.setHoraFim(
                req.horaInicio().plusMinutes(agendamento.getServico().getDuracaoMinutos())
        );

        return toResponse(agendamentoRepository.save(agendamento));
    }

    private AgendamentoResponse toResponse(Agendamento a) {
        return new AgendamentoResponse(
                a.getId(),
                a.getCliente().getUsuario().getNome(),
                a.getBarbeiro().getUsuario().getNome(),
                a.getServico().getNome(),
                a.getDataAgendamento(),
                a.getHoraInicio(),
                a.getHoraFim(),
                a.getStatus(),
                a.getObservacao()
        );
    }
}