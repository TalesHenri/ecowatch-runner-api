package com.ecowatch.runner.service;

import com.ecowatch.runner.dto.CreateMonitorRequestRequest;
import com.ecowatch.runner.dto.MonitorRequestResponse;
import com.ecowatch.runner.entity.MonitorRequest;
import com.ecowatch.runner.entity.MonitorRequestStatus;
import com.ecowatch.runner.repository.MonitoredQuadrantRepository;
import com.ecowatch.runner.repository.MonitorRequestRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class MonitorRequestServiceTest {

    @Test
    void shouldCreateRequest_andReturnWarnings_whenQuadrantAlreadyMonitored() {
        // mocks
        MonitorRequestRepository requestRepo = mock(MonitorRequestRepository.class);
        MonitoredQuadrantRepository monitoredRepo = mock(MonitoredQuadrantRepository.class);

        // service
        MonitorRequestService service = new MonitorRequestService(requestRepo, monitoredRepo);

        // input
        CreateMonitorRequestRequest req = new CreateMonitorRequestRequest(
                "2026-02",
                Set.of("01", "07"),
                "Tales"
        );

        // histórico: "01" já monitorado, "07" não
        when(monitoredRepo.existsByQuadrantCodeAndReferenceMonth(eq("01"), eq("2026-02"))).thenReturn(true);
        when(monitoredRepo.existsByQuadrantCodeAndReferenceMonth(eq("07"), eq("2026-02"))).thenReturn(false);

        // simular save do JPA (id/status/timestamps)
        when(requestRepo.save(any(MonitorRequest.class))).thenAnswer(invocation -> {
            MonitorRequest e = invocation.getArgument(0);
            e.setId(1L);
            if (e.getStatus() == null) e.setStatus(MonitorRequestStatus.PENDENTE);
            if (e.getCreatedAt() == null) e.setCreatedAt(Instant.now());
            if (e.getUpdateAt() == null) e.setUpdateAt(e.getCreatedAt());
            return e;
        });

        // act
        MonitorRequestResponse resp = service.create(req);

        // assert response
        assertEquals(1L, resp.id());
        assertEquals("2026-02", resp.referenceMonth());
        assertTrue(resp.quadrants().containsAll(Set.of("01", "07")));
        assertEquals("PENDENTE", resp.status());
        assertNotNull(resp.createdAt());
        assertNotNull(resp.updatedAt());

        // warnings
        assertEquals(1, resp.warnings().size());
        assertTrue(resp.warnings().get(0).contains("Quadrante 01"));

        // verify interactions
        verify(monitoredRepo, times(1)).existsByQuadrantCodeAndReferenceMonth("01", "2026-02");
        verify(monitoredRepo, times(1)).existsByQuadrantCodeAndReferenceMonth("07", "2026-02");
        verify(requestRepo, times(1)).save(any(MonitorRequest.class));

        // opcional: capturar entidade salva para garantir que foi montada direito
        ArgumentCaptor<MonitorRequest> captor = ArgumentCaptor.forClass(MonitorRequest.class);
        verify(requestRepo).save(captor.capture());
        MonitorRequest saved = captor.getValue();
        assertEquals("2026-02", saved.getReferenceMonth());
        assertTrue(saved.getQuadrants().containsAll(Set.of("01", "07")));
    }
}