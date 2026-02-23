package com.ecowatch.runner.scheduler;

import com.ecowatch.runner.entity.MonitorRequest;
import com.ecowatch.runner.entity.MonitorRequestStatus;
import com.ecowatch.runner.repository.MonitorRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MonitorRequestWorker {
    private final MonitorRequestRepository repo;

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void processPendingRequests() {
        List<MonitorRequest> pending =
                repo.findTop10ByStatusOrderByCreatedAtAsc(MonitorRequestStatus.PENDENTE);
        for (MonitorRequest req : pending) {
            req.setStatus(MonitorRequestStatus.PROCESSANDO); //muda para PROCESSANDO
            repo.save(req);

            if (pending.isEmpty()) {
                return;
            }

            try{
                Thread.sleep(1000); //espera 1seg e finaliza CONCLUIDO ou ERRO
                req.setStatus(MonitorRequestStatus.CONCLUIDO);
            }catch (Exception e){
                req.setStatus(MonitorRequestStatus.ERRO);
            }

            repo.save(req);
        }
    }
}
