package com.barbearia.api.dto;
import java.math.BigDecimal;
public record ServicoResponse(Long id, String nome, String descricao, BigDecimal valor, Integer duracaoMinutos, Boolean ativo) {}
