package com.barbearia.api.controller;

import com.barbearia.api.dto.PagamentoRequest;
import com.barbearia.api.entity.Pagamento;
import com.barbearia.api.service.PagamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService service;

    @PostMapping
    public Pagamento pagar(@RequestBody @Valid PagamentoRequest req) {
        return service.pagar(req);
    }
}