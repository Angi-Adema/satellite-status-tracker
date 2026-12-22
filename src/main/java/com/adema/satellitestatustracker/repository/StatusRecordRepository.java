package com.adema.satellitestatustracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adema.satellitestatustracker.entity.StatusRecord;

public interface StatusRecordRepository extends JpaRepository<StatusRecord, Long> {
    
    List<StatusRecord> findBySatellite_SatelliteIdOrderByTimestampAscRecordIdAsc(String satelliteId);

    Optional<StatusRecord> findFirstBySatellite_SatelliteIdOrderByTimestampDescRecordIdDesc(String satelliteId);
}
