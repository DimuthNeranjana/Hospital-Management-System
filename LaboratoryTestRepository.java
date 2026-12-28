package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.LaboratoryTest;
import com.smartcare.smartcare.entity.TestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LaboratoryTestRepository extends JpaRepository<LaboratoryTest, Integer> {
    List<LaboratoryTest> findByTestStatus(TestStatus status);
    List<LaboratoryTest> findByDoctors_DoctorId(Integer doctorId);
}
