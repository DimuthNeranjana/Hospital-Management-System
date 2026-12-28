package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Treatment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TreatmentRepository extends JpaRepository<Treatment, Integer> {
    List<Treatment> findByPatient_PatientId(Integer patientId);
    List<Treatment> findByDoctor_DoctorId(Integer doctorId);
}
