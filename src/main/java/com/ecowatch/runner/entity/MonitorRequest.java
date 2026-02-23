package com.ecowatch.runner.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity //vira tabela
@Table(name = "monitor_requests") //nome da tabela
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonitorRequest {
    @Id //id gerado automaticamente pelo Postgres
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_month", nullable = false, length = 7) //guarda mês do pedido
    private String referenceMonth;

    @ElementCollection //coleção simples
    @CollectionTable(
            name = "monitor_request_quadrants",
            joinColumns = @JoinColumn(name = "monitor_request_id")
    )
    @Column(name = "quadrant", nullable = false, length = 2)
    private Set<String> quadrants = new LinkedHashSet<>(); //mantém ordem e evita duplicidade

    @Enumerated(EnumType.STRING) //grava PENDENTE  e não numero (evita bug de ordem)
    @Column(nullable = false)
    private MonitorRequestStatus status;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = false)
    private Instant updateAt;

    @PrePersist //rodar metodo automaticamente antes do primeiro INSERT
    public void onCreate() {
        Instant now = Instant.now(); //pega o agora no formato timestamp
        this.createdAt = now;
        this.updateAt = now;
        if(this.status == null){
            this.status = MonitorRequestStatus.PENDENTE;
        }
    }
    @PreUpdate
    public void onUpdate() {
        this.updateAt = Instant.now();
    }
}
