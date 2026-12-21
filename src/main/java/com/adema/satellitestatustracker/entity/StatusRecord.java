package com.adema.satellitestatustracker.entity;

import java.time.Instant;

import com.adema.satellitestatustracker.enums.SatelliteStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

// Use Spring Boot entity annotations to map this class to a database table
@Entity
public class StatusRecord {
    
    // Private instance variables for the status record entity
    // Add Id annotation for the primary key
    @Id
    private Long recordId;
    private Satellite satellite;

    @ManyToOne
    private SatelliteStatus status;
    private Instant timestamp;

    // Create both the no args constructor as well as a parameterized constructor
    public StatusRecord() {
    }

    public StatusRecord(Satellite satellite, SatelliteStatus status) {
        this.satellite = satellite;
        this.status = status;
    }
    
    // Create getter and setter methods for the status record attributes
    public Long getRecordId() {
        return recordId;
    }

    public Satellite getSatellite() {
        return satellite;
    }

    public SatelliteStatus getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

}
