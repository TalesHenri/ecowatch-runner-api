package com.ecowatch.runner.repository;

import com.ecowatch.runner.entity.MonitorRequest;
import com.ecowatch.runner.entity.MonitorRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonitorRequestRepository extends JpaRepository<MonitorRequest, Long> {
    List<MonitorRequest> findTop10ByStatusOrderByCreatedAtAsc(MonitorRequestStatus status);

}
