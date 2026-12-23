package com.adema.satellitestatustracker.dto;

import com.adema.satellitestatustracker.enums.SatelliteStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Use Java Record to prevent the need to write boilerplate code for accessor methods, constructors, equals, hashCode, and toString methods. A Record is used to transfer data between layers in a concise and immutable way.
public record SatelliteRegistrationRequest(

    // Reject null, empty, and whitespace-only satellite IDs
    @NotBlank(message = "Satellite ID is required")
    String satelliteId,

    // Reject null, empty, and whitespace-only satellite names
    @NotBlank(message = "Satellite name is required")
    String satelliteName,

    // Ensure that an initial satellite status is provided
    @NotNull(message = "Initial satellite status is required")
    SatelliteStatus initialStatus

) {
}
