package com.barbearia.api.controller;
import com.barbearia.api.dto.*;
import com.barbearia.api.service.ServicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/servicos") @RequiredArgsConstructor
public class ServicoController {
    private final ServicoService service;
    @PostMapping public ServicoResponse criar(@RequestBody @Valid ServicoRequest req) { return service.criar(req); }
    @GetMapping public List<ServicoResponse> listar() { return service.listarAtivos(); }
    @PutMapping("/{id}") public ServicoResponse atualizar(@PathVariable Long id, @RequestBody @Valid ServicoRequest req) { return service.atualizar(id, req); }
    @DeleteMapping("/{id}") public void inativar(@PathVariable Long id) { service.inativar(id); }
}
