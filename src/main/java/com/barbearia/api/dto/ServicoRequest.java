package com.barbearia.api.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ServicoRequest(@NotBlank String nome, String descricao, @NotNull @Positive BigDecimal valor, @NotNull @Positive Integer duracaoMinutos) {}
