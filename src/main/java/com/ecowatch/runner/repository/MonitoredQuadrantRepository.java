package com.ecowatch.runner.repository;

import com.ecowatch.runner.entity.MonitoredQuadrant;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MonitoredQuadrantRepository extends JpaRepository<MonitoredQuadrant, Long> {
    boolean existsByQuadrantCodeAndReferenceMonth(String quadranteCode, String referenceMonth);//le nome do metodo e cria query automaticamente
}

