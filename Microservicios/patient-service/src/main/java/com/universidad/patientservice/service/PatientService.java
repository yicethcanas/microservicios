package com.universidad.patientservice.service;

import com.universidad.patientservice.model.Patient;
import com.universidad.patientservice.repository.PatientRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Optional<Patient> findById(String id) {
        return patientRepository.findById(id);
    }
}
