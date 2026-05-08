package com.universidad.patientservice.repository;

import com.universidad.patientservice.model.Patient;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryPatientRepository implements PatientRepository {

    private final Map<String, Patient> patients = Map.of(
            "1", new Patient("1", "Maria Gomez", "ACTIVE"),
            "2", new Patient("2", "Juan Perez", "INACTIVE")
    );

    @Override
    public Optional<Patient> findById(String id) {
        return Optional.ofNullable(patients.get(id));
    }
}
