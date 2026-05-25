package com.barbearia.api.dto;
import com.barbearia.api.enums.StatusAgendamento;
import java.time.*;
public record AgendamentoResponse(Long id, String cliente, String barbeiro, String servico, LocalDate dataAgendamento, LocalTime horaInicio, LocalTime horaFim, StatusAgendamento status, String observacao) {}
