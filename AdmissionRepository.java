package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Admission;
import com.smartcare.smartcare.entity.AdmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionRepository extends JpaRepository<Admission, Integer> {
    List<Admission> findByPatient_PatientId(Integer patientId);
    List<Admission> findByAdmissionStatus(AdmissionStatus status);
    List<Admission> findByWard_WardId(Integer wardId);

    long countByWard_WardIdAndAdmissionStatus(Integer wardId, AdmissionStatus status);
}
