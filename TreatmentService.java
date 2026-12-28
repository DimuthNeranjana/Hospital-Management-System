package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Treatment;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.TreatmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreatmentService {

    private final TreatmentRepository treatmentRepository;

    public TreatmentService(TreatmentRepository treatmentRepository) {
        this.treatmentRepository = treatmentRepository;
    }

    public List<Treatment> getAllTreatments() {
        return treatmentRepository.findAll();
    }

    public Treatment getTreatmentById(Integer id) {
        return treatmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Treatment not found with id: " + id));
    }

    public List<Treatment> getTreatmentsByPatient(Integer patientId) {
        return treatmentRepository.findByPatient_PatientId(patientId);
    }

    public List<Treatment> getTreatmentsByDoctor(Integer doctorId) {
        return treatmentRepository.findByDoctor_DoctorId(doctorId);
    }

    public Treatment createTreatment(Treatment treatment) {
        return treatmentRepository.save(treatment);
    }

    public Treatment updateTreatment(Integer id, Treatment updated) {
        Treatment existing = getTreatmentById(id);
        existing.setDiagnosis(updated.getDiagnosis());
        existing.setPrescriptionDetails(updated.getPrescriptionDetails());
        existing.setTreatmentNotes(updated.getTreatmentNotes());
        existing.setTreatmentDate(updated.getTreatmentDate());
        existing.setPatient(updated.getPatient());
        existing.setDoctor(updated.getDoctor());
        return treatmentRepository.save(existing);
    }

    public void deleteTreatment(Integer id) {
        Treatment existing = getTreatmentById(id);
        treatmentRepository.delete(existing);
    }
}
