package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Appointment;
import com.smartcare.smartcare.entity.Doctor;
import com.smartcare.smartcare.entity.Treatment;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.AppointmentRepository;
import com.smartcare.smartcare.repository.DoctorRepository;
import com.smartcare.smartcare.repository.TreatmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final TreatmentRepository treatmentRepository;

    public DoctorService(DoctorRepository doctorRepository,
                         AppointmentRepository appointmentRepository,
                         TreatmentRepository treatmentRepository) {
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
        this.treatmentRepository = treatmentRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Integer id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecializationIgnoreCase(specialization);
    }

    public List<Doctor> getDoctorsByDepartment(Integer deptId) {
        return doctorRepository.findByDepartment_DeptId(deptId);
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Integer id, Doctor updated) {
        Doctor existing = getDoctorById(id);
        existing.setName(updated.getName());
        existing.setSpecialization(updated.getSpecialization());
        existing.setQualification(updated.getQualification());
        existing.setContactNumber(updated.getContactNumber());
        existing.setConsultationFee(updated.getConsultationFee());
        existing.setDepartment(updated.getDepartment());
        return doctorRepository.save(existing);
    }

    @Transactional
    public void deleteDoctor(Integer id) {
        Doctor existing = getDoctorById(id);

        List<Appointment> appointments = appointmentRepository.findByDoctor_DoctorId(id);
        appointmentRepository.deleteAll(appointments);

        List<Treatment> treatments = treatmentRepository.findByDoctor_DoctorId(id);
        treatmentRepository.deleteAll(treatments);

        doctorRepository.delete(existing);
    }
}