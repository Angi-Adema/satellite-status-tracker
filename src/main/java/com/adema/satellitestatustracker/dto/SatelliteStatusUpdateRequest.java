package com.adema.satellitestatustracker.dto;

import com.adema.satellitestatustracker.enums.SatelliteStatus;

import jakarta.validation.constraints.NotNull;

// Java Record used to provide an immutable data structure while automatically generating constructor and accessor methods. 
public record SatelliteStatusUpdateRequest(

    // Ensure that the requested new satellite status is not null.
    @NotNull(message = "Satellite status is required")
    SatelliteStatus status

) {
}
