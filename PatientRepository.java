package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    List<Patient> findByFullNameContainingIgnoreCase(String name);
    List<Patient> findByBloodGroup(String bloodGroup);
}
