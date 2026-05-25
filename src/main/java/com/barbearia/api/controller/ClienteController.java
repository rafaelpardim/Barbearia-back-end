package com.barbearia.api.controller;

import com.barbearia.api.dto.ClienteRequest;
import com.barbearia.api.entity.Cliente;
import com.barbearia.api.entity.Usuario;
import com.barbearia.api.enums.Perfil;
import com.barbearia.api.repository.ClienteRepository;
import com.barbearia.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @PostMapping
    public Cliente criar(@RequestBody ClienteRequest req) {
        Usuario usuario = new Usuario();
        usuario.setNome(req.nome());
        usuario.setEmail(req.email());
        usuario.setSenha(passwordEncoder.encode(req.senha()));
        usuario.setTelefone(req.telefone());
        usuario.setPerfil(Perfil.CLIENTE);
        usuario.setAtivo(true);

        usuarioRepository.save(usuario);

        Cliente cliente = new Cliente();
        cliente.setUsuario(usuario);
        cliente.setCpf(req.cpf());
        cliente.setDataNascimento(req.dataNascimento());

        return clienteRepository.save(cliente);
    }
}