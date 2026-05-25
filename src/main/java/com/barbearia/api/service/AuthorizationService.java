package com.barbearia.api.service;
import com.barbearia.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor
public class AuthorizationService implements UserDetailsService {
    private final UsuarioRepository repository;
    @Override public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = repository.findUserDetailsByEmail(username);
        if (user == null) throw new UsernameNotFoundException("Usuário não encontrado");
        return user;
    }
}
