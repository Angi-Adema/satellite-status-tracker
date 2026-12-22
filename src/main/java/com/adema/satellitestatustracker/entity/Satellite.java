package com.adema.satellitestatustracker.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;

// Create a class to represent a satellite entity with attributes such as id, name, and status
// Use JPA annotations to map this class to a database table
@Entity
public class Satellite {
    
    // Private instance variables for the satellite entity
    // Add Id annotation for the primary key
    @Id
    private String satelliteId;

    // Add column annotation for the satellite name if needed
    @Column(nullable = false)
    private String satelliteName;

    // Declare and initialize a private collection using interface, generic type, and concrete implementation
    @OneToMany(mappedBy = "satellite")   // One satellite can have many status records
    @OrderBy("timestamp ASC, recordId ASC")   // Order the status records by timestamp and recordId in ascending order
    private List<StatusRecord> statusHistory = new ArrayList<>();

    // Create both a no args constructor as well as a parameterized constructor
    public Satellite() {
    }

    public Satellite(String satelliteId, String satelliteName) {
        this.satelliteId = satelliteId;
        this.satelliteName = satelliteName;
    }

    // Create getter and setter methods for the satellite attributes
    public String getSatelliteId() {
        return satelliteId;
    }

    // We do not need a setter for setSatelliteId because Hibernate can populate private fields directly and the parameterized constructor
    // will assign the satelliteId when creating a new Satellite instance

    public String getSatelliteName() {
        return satelliteName;
    }

    public void setSatelliteName(String satelliteName) {
        this.satelliteName = satelliteName;
    }

    public List<StatusRecord> getStatusHistory() {
        return statusHistory;
    }

}

