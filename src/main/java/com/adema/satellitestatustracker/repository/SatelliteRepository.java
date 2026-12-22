package com.adema.satellitestatustracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adema.satellitestatustracker.entity.Satellite;

public interface SatelliteRepository extends JpaRepository<Satellite, String>{
    
}
