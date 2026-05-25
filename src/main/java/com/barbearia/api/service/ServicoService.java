package com.barbearia.api.service;
import com.barbearia.api.dto.*;
import com.barbearia.api.entity.Servico;
import com.barbearia.api.exception.RegraNegocioException;
import com.barbearia.api.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class ServicoService {
    private final ServicoRepository repository;
    public ServicoResponse criar(ServicoRequest req) {
        var s = Servico.builder().nome(req.nome()).descricao(req.descricao()).valor(req.valor()).duracaoMinutos(req.duracaoMinutos()).ativo(true).build();
        return toResponse(repository.save(s));
    }
    public List<ServicoResponse> listarAtivos() { return repository.findByAtivoTrue().stream().map(this::toResponse).toList(); }
    public ServicoResponse atualizar(Long id, ServicoRequest req) {
        var s = repository.findById(id).orElseThrow(() -> new RegraNegocioException("Serviço não encontrado"));
        s.setNome(req.nome()); s.setDescricao(req.descricao()); s.setValor(req.valor()); s.setDuracaoMinutos(req.duracaoMinutos());
        return toResponse(repository.save(s));
    }
    public void inativar(Long id) { var s = repository.findById(id).orElseThrow(() -> new RegraNegocioException("Serviço não encontrado")); s.setAtivo(false); repository.save(s); }
    private ServicoResponse toResponse(Servico s) { return new ServicoResponse(s.getId(), s.getNome(), s.getDescricao(), s.getValor(), s.getDuracaoMinutos(), s.getAtivo()); }
}
