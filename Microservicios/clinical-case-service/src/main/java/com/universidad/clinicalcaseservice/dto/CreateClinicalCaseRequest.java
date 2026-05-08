package com.universidad.clinicalcaseservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateClinicalCaseRequest(
        @NotBlank String patientId,
        @NotBlank String symptom,
        @NotBlank String severity
) {
}
