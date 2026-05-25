package com.barbearia.api.controller;

import com.barbearia.api.dto.AgendamentoRequest;
import com.barbearia.api.dto.AgendamentoResponse;
import com.barbearia.api.dto.ReagendamentoRequest;
import com.barbearia.api.enums.StatusAgendamento;
import com.barbearia.api.service.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService service;

    @PostMapping
    public AgendamentoResponse criar(@RequestBody @Valid AgendamentoRequest req) {
        return service.criar(req);
    }

    @GetMapping
    public List<AgendamentoResponse> porData(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate data
    ) {
        return service.listarPorData(data);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<AgendamentoResponse> porCliente(@PathVariable Long clienteId) {
        return service.listarPorCliente(clienteId);
    }

    @GetMapping("/barbeiro/{barbeiroId}")
    public List<AgendamentoResponse> porBarbeiro(
            @PathVariable Long barbeiroId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate data
    ) {
        return service.agendaBarbeiro(barbeiroId, data);
    }

    @PatchMapping("/{id}/status")
    public AgendamentoResponse status(
            @PathVariable Long id,
            @RequestParam StatusAgendamento status
    ) {
        return service.alterarStatus(id, status);
    }

    @PatchMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        service.cancelar(id);
    }

    @PatchMapping("/{id}/reagendar")
    public AgendamentoResponse reagendar(
            @PathVariable Long id,
            @RequestBody ReagendamentoRequest req
    ) {
        return service.reagendar(id, req);
    }
}