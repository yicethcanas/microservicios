package com.universidad.clinicalcaseservice.client;

import com.universidad.clinicalcaseservice.model.Patient;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class PatientClient {

    private final RestTemplate restTemplate;
    private final String patientServiceBaseUrl;

    public PatientClient(
            RestTemplate restTemplate,
            @Value("${patient-service.base-url}") String patientServiceBaseUrl
    ) {
        this.restTemplate = restTemplate;
        this.patientServiceBaseUrl = patientServiceBaseUrl;
    }

    public Optional<Patient> findPatientById(String id) {
        try {
            Patient patient = restTemplate.getForObject(
                    patientServiceBaseUrl + "/patients/{id}",
                    Patient.class,
                    id
            );
            return Optional.ofNullable(patient);
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }
}
