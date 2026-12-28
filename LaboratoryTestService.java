package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.LaboratoryTest;
import com.smartcare.smartcare.entity.TestStatus;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.LaboratoryTestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaboratoryTestService {

    private final LaboratoryTestRepository laboratoryTestRepository;

    public LaboratoryTestService(LaboratoryTestRepository laboratoryTestRepository) {
        this.laboratoryTestRepository = laboratoryTestRepository;
    }

    public List<LaboratoryTest> getAllLabTests() {
        return laboratoryTestRepository.findAll();
    }

    public LaboratoryTest getLabTestById(Integer id) {
        return laboratoryTestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory test not found with id: " + id));
    }

    public List<LaboratoryTest> getLabTestsByStatus(TestStatus status) {
        return laboratoryTestRepository.findByTestStatus(status);
    }

    public List<LaboratoryTest> getLabTestsByDoctor(Integer doctorId) {
        return laboratoryTestRepository.findByDoctors_DoctorId(doctorId);
    }

    public LaboratoryTest createLabTest(LaboratoryTest labTest) {
        return laboratoryTestRepository.save(labTest);
    }

    public LaboratoryTest updateLabTest(Integer id, LaboratoryTest updated) {
        LaboratoryTest existing = getLabTestById(id);
        existing.setTestName(updated.getTestName());
        existing.setTestDate(updated.getTestDate());
        existing.setTestResult(updated.getTestResult());
        existing.setTechnicianName(updated.getTechnicianName());
        existing.setTestStatus(updated.getTestStatus());
        return laboratoryTestRepository.save(existing);
    }

    public void deleteLabTest(Integer id) {
        LaboratoryTest existing = getLabTestById(id);
        laboratoryTestRepository.delete(existing);
    }
}
