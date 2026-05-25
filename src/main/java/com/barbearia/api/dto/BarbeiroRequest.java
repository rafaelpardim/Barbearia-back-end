package com.barbearia.api.dto;

import java.math.BigDecimal;

public record BarbeiroRequest(
        String nome,
        String email,
        String senha,
        String telefone,
        String cpf,
        BigDecimal percentualComissao
) {
}