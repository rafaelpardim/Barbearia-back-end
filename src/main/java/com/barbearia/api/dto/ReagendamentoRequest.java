package com.barbearia.api.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReagendamentoRequest(
        LocalDate dataAgendamento,
        LocalTime horaInicio
) {
}