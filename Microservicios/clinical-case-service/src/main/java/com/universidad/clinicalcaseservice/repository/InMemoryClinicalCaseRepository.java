package com.universidad.clinicalcaseservice.repository;

import com.universidad.clinicalcaseservice.model.ClinicalCase;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryClinicalCaseRepository implements ClinicalCaseRepository {

    private final List<ClinicalCase> clinicalCases = new ArrayList<>();

    @Override
    public synchronized ClinicalCase save(ClinicalCase clinicalCase) {
        clinicalCases.add(clinicalCase);
        return clinicalCase;
    }

    @Override
    public synchronized List<ClinicalCase> findAll() {
        return List.copyOf(clinicalCases);
    }
}
