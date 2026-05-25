package com.barbearia.api.entity;
import com.barbearia.api.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.*;
import java.time.*;
@Entity @Table(name = "agendamentos", uniqueConstraints = @UniqueConstraint(columnNames = {"barbeiro_id", "dataAgendamento", "horaInicio"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Agendamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    @ManyToOne(optional = false) @JoinColumn(name = "barbeiro_id")
    private Barbeiro barbeiro;
    @ManyToOne(optional = false) @JoinColumn(name = "servico_id")
    private Servico servico;
    @Column(nullable = false)
    private LocalDate dataAgendamento;
    @Column(nullable = false)
    private LocalTime horaInicio;
    @Column(nullable = false)
    private LocalTime horaFim;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private StatusAgendamento status = StatusAgendamento.AGENDADO;
    private String observacao;
    private LocalDateTime criadoEm = LocalDateTime.now();
}
