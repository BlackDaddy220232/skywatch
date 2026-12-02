package com.skywatch.contracts;

import java.time.Instant;

public record TelemetryPointEvent(String icao24, String callsign, Instant timestamp, Double latitude,
                                  Double longitude, Double baroAltitude, Double geoAltitude, Double groundSpeed, Double heading,
                                  Double verticalRate, String squawk,Boolean onGround,TelemetrySource  source) {

}
