package com.barbearia.api.entity;
import com.barbearia.api.enums.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name = "pagamentos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pagamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false) @JoinColumn(name = "agendamento_id", unique = true)
    private Agendamento agendamento;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private FormaPagamento formaPagamento;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private StatusPagamento status = StatusPagamento.PENDENTE;
    private LocalDateTime dataPagamento;
}
