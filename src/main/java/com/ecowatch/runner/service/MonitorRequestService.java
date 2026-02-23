package com.ecowatch.runner.service;

import com.ecowatch.runner.dto.CreateMonitorRequestRequest;
import com.ecowatch.runner.dto.MonitorRequestResponse;
import com.ecowatch.runner.entity.MonitorRequest;
import com.ecowatch.runner.repository.MonitorRequestRepository;
import com.ecowatch.runner.repository.MonitoredQuadrantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MonitorRequestService {
    private final MonitorRequestRepository requestRepo;
    private final MonitoredQuadrantRepository monitoredRepo;

    @Transactional
    public MonitorRequestResponse create(CreateMonitorRequestRequest req){
        List<String> warnings = new ArrayList<>();
        for (String q : req.quadrants()) { //percorre quadrantes pedidos, consulta historico e gera avisos
            boolean already = monitoredRepo.existsByQuadrantCodeAndReferenceMonth(q, req.referenceMonth());
            if (already){
                warnings.add("Quadrante " + q + " já foi monitorado em " + req.referenceMonth() + ".");
            }
        }

        MonitorRequest entity = MonitorRequest.builder() //monta pedido com dados essenciais
                .referenceMonth(req.referenceMonth())
                .quadrants(req.quadrants())
                .status(null) //sera setado para PENDENTE no @PrePersist, garantindo status inicial sempre certo
                .build();
        entity = requestRepo.save(entity); //salva no banco e obtem id

        return new MonitorRequestResponse(
                entity.getId(),
                entity.getReferenceMonth(),
                entity.getQuadrants(),
                entity.getStatus().name(),
                entity.getCreatedAt(),
                entity.getUpdateAt(),
                warnings
        );
    }

    @Transactional (readOnly = true) //melhora intenção e ajuda performance
    public MonitorRequestResponse getById(Long id) {
        MonitorRequest entity = requestRepo.findById(id) //busca pedido pelo id
                .orElseThrow(() -> new IllegalArgumentException("MonitorRequest " + id + " não encontrado."));
        return new MonitorRequestResponse( //estado do pedido
                entity.getId(),
                entity.getReferenceMonth(),
                entity.getQuadrants(),
                entity.getStatus().name(),
                entity.getCreatedAt(),
                entity.getUpdateAt(),
                List.of() //deixa warnings vazio na consulta
        );
    }

}
