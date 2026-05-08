package com.universidad.clinicalcaseservice.service;

import com.universidad.clinicalcaseservice.client.PatientClient;
import com.universidad.clinicalcaseservice.dto.CreateClinicalCaseRequest;
import com.universidad.clinicalcaseservice.model.ClinicalCase;
import com.universidad.clinicalcaseservice.model.Event;
import com.universidad.clinicalcaseservice.model.Patient;
import com.universidad.clinicalcaseservice.repository.ClinicalCaseRepository;
import com.universidad.clinicalcaseservice.repository.EventRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ClinicalCaseService {

    private static final String ACTIVE_STATUS = "ACTIVE";
    private static final String CLINICAL_CASE_CREATED = "ClinicalCaseCreated";

    private final PatientClient patientClient;
    private final ClinicalCaseRepository clinicalCaseRepository;
    private final EventRepository eventRepository;

    public ClinicalCaseService(
            PatientClient patientClient,
            ClinicalCaseRepository clinicalCaseRepository,
            EventRepository eventRepository
    ) {
        this.patientClient = patientClient;
        this.clinicalCaseRepository = clinicalCaseRepository;
        this.eventRepository = eventRepository;
    }

    public ClinicalCase create(CreateClinicalCaseRequest request) {
        Patient patient = patientClient.findPatientById(request.patientId())
                .orElseThrow(() -> new ClinicalCaseException("El paciente no existe"));

        if (!ACTIVE_STATUS.equals(patient.status())) {
            throw new ClinicalCaseException("El paciente no esta activo");
        }

        ClinicalCase clinicalCase = new ClinicalCase(
                UUID.randomUUID().toString(),
                request.patientId(),
                request.symptom(),
                request.severity(),
                Instant.now()
        );
        ClinicalCase savedClinicalCase = clinicalCaseRepository.save(clinicalCase);

        Event event = new Event(
                CLINICAL_CASE_CREATED,
                request.patientId(),
                request.symptom(),
                request.severity(),
                Instant.now()
        );
        eventRepository.save(event);
        System.out.println("Evento generado: " + event);

        return savedClinicalCase;
    }

    public List<ClinicalCase> findAll() {
        return clinicalCaseRepository.findAll();
    }
}
