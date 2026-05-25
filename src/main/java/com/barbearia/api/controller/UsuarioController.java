package com.barbearia.api.controller;

import com.barbearia.api.dto.*;
import com.barbearia.api.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.barbearia.api.enums.Perfil;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public UsuarioResponse criar(@RequestBody @Valid UsuarioRequest req) {
        return service.criar(req);
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar();
    }

    @PostMapping("/criar-teste")
    public UsuarioResponse criarUsuarioTeste() {
        UsuarioRequest req = new UsuarioRequest(
                "Cliente Teste",
                "cliente@barbearia.com",
                "123456",
                "34999999999",
                Perfil.CLIENTE
        );

        return service.criar(req);
    }
}