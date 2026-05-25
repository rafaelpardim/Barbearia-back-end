package com.barbearia.api.service;
import com.barbearia.api.dto.PagamentoRequest;
import com.barbearia.api.entity.Pagamento;
import com.barbearia.api.enums.*;
import com.barbearia.api.exception.RegraNegocioException;
import com.barbearia.api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
@Service @RequiredArgsConstructor
public class PagamentoService {
    private final AgendamentoRepository agendamentoRepository;
    private final PagamentoRepository pagamentoRepository;
    public Pagamento pagar(PagamentoRequest req) {
        var ag = agendamentoRepository.findById(req.agendamentoId()).orElseThrow(() -> new RegraNegocioException("Agendamento não encontrado"));
        Pagamento p = Pagamento.builder().agendamento(ag).valor(ag.getServico().getValor()).formaPagamento(req.formaPagamento()).status(StatusPagamento.PAGO).dataPagamento(LocalDateTime.now()).build();
        ag.setStatus(StatusAgendamento.CONCLUIDO);
        agendamentoRepository.save(ag);
        return pagamentoRepository.save(p);
    }
}
