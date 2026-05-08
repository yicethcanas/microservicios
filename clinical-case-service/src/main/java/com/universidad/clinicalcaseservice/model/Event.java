package com.universidad.clinicalcaseservice.model;

import java.time.Instant;

public record Event(
        String type,
        String patientId,
        String symptom,
        String severity,
        Instant occurredAt
) {
}
