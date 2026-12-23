package com.adema.satellitestatustracker.dto;

import java.time.Instant;

import com.adema.satellitestatustracker.enums.SatelliteStatus;

// Java Record used to return a satellite status history entry to the client. The Java Record provides an immutable data structure for transferring status data. Again, it provides an immutable data structure that transfers status without exposing internal implementation details.
public record StatusRecordResponse(
    Long recordId,
    String satelliteId,
    SatelliteStatus status,
    Instant timestamp) {
}
