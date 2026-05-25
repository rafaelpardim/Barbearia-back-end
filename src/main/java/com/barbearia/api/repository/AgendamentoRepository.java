package com.barbearia.api.repository;
import com.barbearia.api.entity.Agendamento;
import com.barbearia.api.enums.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.*;
import java.util.List;
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    boolean existsByBarbeiroIdAndDataAgendamentoAndHoraInicioAndStatusNot(Long barbeiroId, LocalDate data, LocalTime horaInicio, StatusAgendamento status);
    List<Agendamento> findByDataAgendamento(LocalDate data);
    List<Agendamento> findByClienteId(Long clienteId);
    List<Agendamento> findByBarbeiroIdAndDataAgendamento(Long barbeiroId, LocalDate data);
}
