package com.shoplite.health;

import java.time.OffsetDateTime;

public record HealthResponse(String app, String status, OffsetDateTime time) {
}