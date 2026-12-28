package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.AdmissionStatus;
import com.smartcare.smartcare.entity.Admission;
import com.smartcare.smartcare.service.AdmissionService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
public class AdmissionController {

    private final AdmissionService admissionService;

    public AdmissionController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @GetMapping
    public List<Admission> getAllAdmissions() {
        return admissionService.getAllAdmissions();
    }

    @GetMapping("/{id}")
    public Admission getAdmissionById(@PathVariable Integer id) {
        return admissionService.getAdmissionById(id);
    }

    @GetMapping("/by_patient/{patientId}")
    public List<Admission> getAdmissionsByPatient(@PathVariable Integer patientId) {
        return admissionService.getAdmissionsByPatient(patientId);
    }

    @GetMapping("/by_status")
    public List<Admission> getAdmissionsByStatus(@RequestParam AdmissionStatus status) {
        return admissionService.getAdmissionsByStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Admission createAdmission(@RequestBody Admission admission) {
        return admissionService.createAdmission(admission);
    }

    @PutMapping("/{id}")
    public Admission updateAdmission(@PathVariable Integer id, @RequestBody Admission updated) {
        return admissionService.updateAdmission(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmission(@PathVariable Integer id) {
        admissionService.deleteAdmission(id);
        return ResponseEntity.noContent().build();
    }
}
