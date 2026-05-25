package com.barbearia.api.dto;

import java.time.LocalDate;

public record ClienteRequest(
        String nome,
        String email,
        String senha,
        String telefone,
        String cpf,
        LocalDate dataNascimento
) {
}