package com.barbearia.api.controller;

import com.barbearia.api.dto.BarbeiroRequest;
import com.barbearia.api.entity.Barbeiro;
import com.barbearia.api.entity.Usuario;
import com.barbearia.api.enums.Perfil;
import com.barbearia.api.repository.BarbeiroRepository;
import com.barbearia.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/barbeiros")
@RequiredArgsConstructor
public class BarbeiroController {

    private final BarbeiroRepository barbeiroRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public List<Barbeiro> listar() {
        return barbeiroRepository.findAll();
    }

    @PostMapping
    public Barbeiro criar(@RequestBody BarbeiroRequest req) {
        Usuario usuario = new Usuario();
        usuario.setNome(req.nome());
        usuario.setEmail(req.email());
        usuario.setSenha(passwordEncoder.encode(req.senha()));
        usuario.setTelefone(req.telefone());
        usuario.setPerfil(Perfil.BARBEIRO);
        usuario.setAtivo(true);

        usuarioRepository.save(usuario);

        Barbeiro barbeiro = new Barbeiro();
        barbeiro.setUsuario(usuario);
        barbeiro.setCpf(req.cpf());
        barbeiro.setPercentualComissao(
                req.percentualComissao() != null ? req.percentualComissao() : new BigDecimal("50.00")
        );
        barbeiro.setAtivo(true);

        return barbeiroRepository.save(barbeiro);
    }
}