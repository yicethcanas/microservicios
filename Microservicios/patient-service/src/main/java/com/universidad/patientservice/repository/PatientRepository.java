package com.universidad.patientservice.repository;

import com.universidad.patientservice.model.Patient;
import java.util.Optional;

public interface PatientRepository {

    Optional<Patient> findById(String id);
}
