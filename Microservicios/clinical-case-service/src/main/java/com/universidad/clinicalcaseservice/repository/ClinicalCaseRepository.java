package com.universidad.clinicalcaseservice.repository;

import com.universidad.clinicalcaseservice.model.ClinicalCase;
import java.util.List;

public interface ClinicalCaseRepository {

    ClinicalCase save(ClinicalCase clinicalCase);

    List<ClinicalCase> findAll();
}
