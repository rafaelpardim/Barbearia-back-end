package com.barbearia.api.controller;
import com.barbearia.api.dto.*;
import com.barbearia.api.entity.Usuario;
import com.barbearia.api.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid LoginRequest req) {
        var authToken = new UsernamePasswordAuthenticationToken(req.email(), req.senha());
        var auth = authenticationManager.authenticate(authToken);
        return new LoginResponse(tokenService.gerarToken((Usuario) auth.getPrincipal()));
    }
}
