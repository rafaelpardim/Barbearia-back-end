package com.barbearia.api.dto;
import com.barbearia.api.enums.FormaPagamento;
import jakarta.validation.constraints.*;
public record PagamentoRequest(@NotNull Long agendamentoId, @NotNull FormaPagamento formaPagamento) {}
