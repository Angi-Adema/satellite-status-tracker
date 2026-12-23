package com.adema.satellitestatustracker.dto;

import jakarta.validation.constraints.NotBlank;

// Java Record used to provide an immutable data structure while automatically generating constructor and accessor methods. 
public record SatelliteNameUpdateRequest(

    // Ensures that the satellite name is not null, empty, or whitespace-only
    @NotBlank(message = "Satellite name is required")
    String satelliteName

) {
}
