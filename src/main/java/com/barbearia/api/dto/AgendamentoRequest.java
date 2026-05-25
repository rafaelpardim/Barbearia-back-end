package com.barbearia.api.dto;
import jakarta.validation.constraints.*;
import java.time.*;
public record AgendamentoRequest(@NotNull Long clienteId, @NotNull Long barbeiroId, @NotNull Long servicoId, @NotNull LocalDate dataAgendamento, @NotNull LocalTime horaInicio, String observacao) {}
