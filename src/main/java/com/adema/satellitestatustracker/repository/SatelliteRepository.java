package com.adema.satellitestatustracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adema.satellitestatustracker.entity.Satellite;

// Utilize the JpaRepository internal methods to accomplish CRUD operations on Satellite entities
public interface SatelliteRepository extends JpaRepository<Satellite, String>{
    
}
