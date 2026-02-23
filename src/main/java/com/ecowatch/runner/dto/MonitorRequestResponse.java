package com.ecowatch.runner.dto;

import java.time.Instant;
import java.util.List;
import java.util.Set;

public record MonitorRequestResponse ( //devolve o estado do pedido
        Long id,
        String referenceMonth,
        Set<String> quadrants,
        String status,
        Instant createdAt,
        Instant updatedAt,
        List<String> warnings //mensagem de alerta
){}
