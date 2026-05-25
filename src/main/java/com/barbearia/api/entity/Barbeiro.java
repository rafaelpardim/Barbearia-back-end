package com.barbearia.api.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name = "barbeiros")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Barbeiro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false) @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario;
    private String cpf;
    private BigDecimal percentualComissao = new BigDecimal("50.00");
    private Boolean ativo = true;
}
