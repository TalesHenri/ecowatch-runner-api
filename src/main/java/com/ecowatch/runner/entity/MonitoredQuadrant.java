package com.ecowatch.runner.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity //vira tabela no banco
@Table(name = "monitored_quadrants", //define nome da tabela
    uniqueConstraints = {
        @UniqueConstraint( //cria regra de negócio
                name = "uk_quadrant_month",
                columnNames = {"quadrant_code", "reference_month"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder //cria objeto de forma limpa

public class MonitoredQuadrant {
    @Id //identificador unico
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Postgre gera ID sozinho
    private Long id;

    @Column(name = "quadrant_code", nullable = false, length = 2) //"quadrant_code" coluna no banco/nullabe=false obrigatorio/length=2 dois digitos
    private String quadrantCode;

    @Column(name = "reference_month", nullable = false, length = 7)
    private String referenceMonth;

    @Column(name = "monitored_at", nullable = false, updatable = false) //data
    private Instant monitoredAt;

    @Column(name = "monitored_by", nullable = false) //quem fez
    private String monitoredBy;

    @Column(name = "source", nullable = false) //origem
    private String source;

    @PrePersist //deve roda antes do primeiro insert
    public void onCreate() {
        this.monitoredAt = Instant.now();
    }
}
