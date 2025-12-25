package com.kkaplan.bilet_bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kkaplan.bilet_bank.model.FlightLog;

@Repository
public interface FlightLogRepository extends JpaRepository<FlightLog, Long> {
    // Standart kaydetme işlemleri için save() metodu otomatik gelir.
}