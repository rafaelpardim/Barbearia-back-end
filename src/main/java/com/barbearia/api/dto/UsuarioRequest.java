package com.barbearia.api.dto;
import com.barbearia.api.enums.Perfil;
import jakarta.validation.constraints.*;
public record UsuarioRequest(@NotBlank String nome, @Email @NotBlank String email, @NotBlank String senha, String telefone, @NotNull Perfil perfil) {}
