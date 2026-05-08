package com.universidad.clinicalcaseservice.controller;

import com.universidad.clinicalcaseservice.dto.CreateClinicalCaseRequest;
import com.universidad.clinicalcaseservice.model.ClinicalCase;
import com.universidad.clinicalcaseservice.service.ClinicalCaseService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clinical-cases")
public class ClinicalCaseController {

    private final ClinicalCaseService clinicalCaseService;

    public ClinicalCaseController(ClinicalCaseService clinicalCaseService) {
        this.clinicalCaseService = clinicalCaseService;
    }

    @PostMapping
    public ResponseEntity<ClinicalCase> create(@Valid @RequestBody CreateClinicalCaseRequest request) {
        ClinicalCase clinicalCase = clinicalCaseService.create(request);
        return ResponseEntity
                .created(URI.create("/clinical-cases/" + clinicalCase.id()))
                .body(clinicalCase);
    }

    @GetMapping
    public List<ClinicalCase> findAll() {
        return clinicalCaseService.findAll();
    }
}
