package com.adema.satellitestatustracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adema.satellitestatustracker.entity.StatusRecord;

public interface StatusRecordRepository extends JpaRepository<StatusRecord, Long> {
    
    // Custom query to obtain all status records for a specific satellite, ordered by timestamp and record ID in ascending order
    List<StatusRecord> findBySatellite_SatelliteIdOrderByTimestampAscRecordIdAsc(String satelliteId);

    // Custom query consisting of Optional to obtain the most recent status record for a specific satellite, ordered by timestamp and record ID in descending order
    Optional<StatusRecord> findFirstBySatellite_SatelliteIdOrderByTimestampDescRecordIdDesc(String satelliteId);
}
