package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Admission;
import com.smartcare.smartcare.entity.AdmissionStatus;
import com.smartcare.smartcare.entity.Ward;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.exception.WardCapacityExceededException;
import com.smartcare.smartcare.repository.AdmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final WardService wardService;

    public AdmissionService(AdmissionRepository admissionRepository, WardService wardService) {
        this.admissionRepository = admissionRepository;
        this.wardService = wardService;
    }

    private void checkBedAvailable(Ward ward) {
        long occupied = admissionRepository.countByWard_WardIdAndAdmissionStatus(ward.getWardId(), AdmissionStatus.Admitted);
        if (occupied >= ward.getTotalBeds()) {
            throw new WardCapacityExceededException(
                    "Ward '" + ward.getWardName() + "' is at full bed capacity ("
                            + ward.getTotalBeds() + " beds) - no beds available");
        }
    }

    public List<Admission> getAllAdmissions() {
        return admissionRepository.findAll();
    }

    public Admission getAdmissionById(Integer id) {
        return admissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found with id: " + id));
    }

    public List<Admission> getAdmissionsByPatient(Integer patientId) {
        return admissionRepository.findByPatient_PatientId(patientId);
    }

    public List<Admission> getAdmissionsByStatus(AdmissionStatus status) {
        return admissionRepository.findByAdmissionStatus(status);
    }

    public Admission createAdmission(Admission admission) {
        Ward ward = wardService.getWardById(admission.getWard().getWardId());
        if (admission.getAdmissionStatus() == AdmissionStatus.Admitted) {
            checkBedAvailable(ward);
        }
        admission.setWard(ward);
        return admissionRepository.save(admission);
    }

    public Admission updateAdmission(Integer id, Admission updated) {
        Admission existing = getAdmissionById(id);
        Ward newWard = wardService.getWardById(updated.getWard().getWardId());

        boolean wardChanged = !existing.getWard().getWardId().equals(newWard.getWardId());
        boolean becomingAdmitted = existing.getAdmissionStatus() != AdmissionStatus.Admitted
                && updated.getAdmissionStatus() == AdmissionStatus.Admitted;

        if (updated.getAdmissionStatus() == AdmissionStatus.Admitted && (wardChanged || becomingAdmitted)) {
            checkBedAvailable(newWard);
        }

        existing.setAdmissionDate(updated.getAdmissionDate());
        existing.setDischargeDate(updated.getDischargeDate());
        existing.setAdmissionStatus(updated.getAdmissionStatus());
        existing.setWard(newWard);
        existing.setPatient(updated.getPatient());
        return admissionRepository.save(existing);
    }

    public void deleteAdmission(Integer id) {
        Admission existing = getAdmissionById(id);
        admissionRepository.delete(existing);
    }
}
