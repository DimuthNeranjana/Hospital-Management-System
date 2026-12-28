package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.Treatment;
import com.smartcare.smartcare.service.TreatmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/treatments")
public class TreatmentController {

    private final TreatmentService treatmentService;

    public TreatmentController(TreatmentService treatmentService) {
        this.treatmentService = treatmentService;
    }

    @GetMapping
    public List<Treatment> getAllTreatments() {
        return treatmentService.getAllTreatments();
    }

    @GetMapping("/{id}")
    public Treatment getTreatmentById(@PathVariable Integer id) {
        return treatmentService.getTreatmentById(id);
    }

    @GetMapping("/by_patient/{patientId}")
    public List<Treatment> getTreatmentsByPatient(@PathVariable Integer patientId) {
        return treatmentService.getTreatmentsByPatient(patientId);
    }

    @GetMapping("/by_doctor/{doctorId}")
    public List<Treatment> getTreatmentsByDoctor(@PathVariable Integer doctorId) {
        return treatmentService.getTreatmentsByDoctor(doctorId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Treatment createTreatment(@RequestBody Treatment treatment) {
        return treatmentService.createTreatment(treatment);
    }

    @PutMapping("/{id}")
    public Treatment updateTreatment(@PathVariable Integer id, @RequestBody Treatment updated) {
        return treatmentService.updateTreatment(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTreatment(@PathVariable Integer id) {
        treatmentService.deleteTreatment(id);
        return ResponseEntity.noContent().build();
    }
}
