package com.adema.satellitestatustracker.dto;

import java.time.Instant;

import com.adema.satellitestatustracker.enums.SatelliteStatus;

// Java Record used to provide an immutable data structure while automatically generating a constructor and accessor methods. Represents satellite data returned to the client without exposing internal implementation details. (Outgoing data)
public record SatelliteResponse(
    String satelliteId,
    String satelliteName,
    SatelliteStatus currentStatus,
    Instant timestamp
) {
}
