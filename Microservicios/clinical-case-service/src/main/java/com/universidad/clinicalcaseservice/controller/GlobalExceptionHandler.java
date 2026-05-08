package com.universidad.clinicalcaseservice.controller;

import com.universidad.clinicalcaseservice.service.ClinicalCaseException;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClinicalCaseException.class)
    public ResponseEntity<Map<String, String>> handleClinicalCaseException(ClinicalCaseException exception) {
        return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException() {
        return ResponseEntity.badRequest().body(Map.of("message", "patientId, symptom y severity son obligatorios"));
    }
}
