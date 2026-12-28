package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.LaboratoryTest;
import com.smartcare.smartcare.entity.TestStatus;
import com.smartcare.smartcare.service.LaboratoryTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-tests")
public class LaboratoryTestController {

    private final LaboratoryTestService laboratoryTestService;

    public LaboratoryTestController(LaboratoryTestService laboratoryTestService) {
        this.laboratoryTestService = laboratoryTestService;
    }

    @GetMapping
    public List<LaboratoryTest> getAllLabTests() {
        return laboratoryTestService.getAllLabTests();
    }

    @GetMapping("/{id}")
    public LaboratoryTest getLabTestById(@PathVariable Integer id) {
        return laboratoryTestService.getLabTestById(id);
    }

    @GetMapping("/by_status")
    public List<LaboratoryTest> getLabTestsByStatus(@RequestParam TestStatus status) {
        return laboratoryTestService.getLabTestsByStatus(status);
    }

    @GetMapping("/by_doctor/{doctorId}")
    public List<LaboratoryTest> getLabTestsByDoctor(@PathVariable Integer doctorId) {
        return laboratoryTestService.getLabTestsByDoctor(doctorId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LaboratoryTest createLabTest(@RequestBody LaboratoryTest labTest) {
        return laboratoryTestService.createLabTest(labTest);
    }

    @PutMapping("/{id}")
    public LaboratoryTest updateLabTest(@PathVariable Integer id, @RequestBody LaboratoryTest updated) {
        return laboratoryTestService.updateLabTest(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLabTest(@PathVariable Integer id) {
        laboratoryTestService.deleteLabTest(id);
        return ResponseEntity.noContent().build();
    }
}

