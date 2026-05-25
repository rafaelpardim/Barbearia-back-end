package com.barbearia.api.dto;
import com.barbearia.api.enums.Perfil;
public record UsuarioResponse(Long id, String nome, String email, String telefone, Perfil perfil, Boolean ativo) {}
