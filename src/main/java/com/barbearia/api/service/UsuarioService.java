package com.barbearia.api.service;
import com.barbearia.api.dto.*;
import com.barbearia.api.entity.*;
import com.barbearia.api.enums.Perfil;
import com.barbearia.api.exception.RegraNegocioException;
import com.barbearia.api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;
    private final PasswordEncoder encoder;
    public UsuarioResponse criar(UsuarioRequest req) {
        usuarioRepository.findByEmail(req.email()).ifPresent(u -> { throw new RegraNegocioException("E-mail já cadastrado"); });
        Usuario u = Usuario.builder().nome(req.nome()).email(req.email()).senha(encoder.encode(req.senha())).telefone(req.telefone()).perfil(req.perfil()).ativo(true).build();
        u = usuarioRepository.save(u);
        if (req.perfil() == Perfil.CLIENTE) clienteRepository.save(Cliente.builder().usuario(u).build());
        if (req.perfil() == Perfil.BARBEIRO) barbeiroRepository.save(Barbeiro.builder().usuario(u).build());
        return toResponse(u);
    }
    public List<UsuarioResponse> listar() { return usuarioRepository.findAll().stream().map(this::toResponse).toList(); }
    private UsuarioResponse toResponse(Usuario u) { return new UsuarioResponse(u.getId(), u.getNome(), u.getEmail(), u.getTelefone(), u.getPerfil(), u.getAtivo()); }
}
