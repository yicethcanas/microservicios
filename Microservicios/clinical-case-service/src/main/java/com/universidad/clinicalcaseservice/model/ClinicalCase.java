package com.universidad.clinicalcaseservice.model;

import java.time.Instant;

public record ClinicalCase(
        String id,
        String patientId,
        String symptom,
        String severity,
        Instant createdAt
) {
}
