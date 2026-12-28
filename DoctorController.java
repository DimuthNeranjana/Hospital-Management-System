package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.Doctor;
import com.smartcare.smartcare.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Integer id) {
        return doctorService.getDoctorById(id);
    }

    @GetMapping("/by_specialization")
    public List<Doctor> getDoctorsBySpecialization(@RequestParam String specialization) {
        return doctorService.getDoctorsBySpecialization(specialization);
    }

    @GetMapping("/by_department/{deptId}")
    public List<Doctor> getDoctorsByDepartment(@PathVariable Integer deptId) {
        return doctorService.getDoctorsByDepartment(deptId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.createDoctor(doctor);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Integer id, @RequestBody Doctor updated) {
        return doctorService.updateDoctor(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Integer id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}