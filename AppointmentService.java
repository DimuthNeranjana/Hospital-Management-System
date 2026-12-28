package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Appointment;
import com.smartcare.smartcare.entity.AppointmentStatus;
import com.smartcare.smartcare.entity.Doctor;
import com.smartcare.smartcare.entity.Patient;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.AppointmentRepository;
import com.smartcare.smartcare.repository.DoctorRepository;
import com.smartcare.smartcare.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Integer id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
    }

    public List<Appointment> getAppointmentsByPatient(Integer patientId) {
        return appointmentRepository.findByPatient_PatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(Integer doctorId) {
        return appointmentRepository.findByDoctor_DoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentRepository.findByAppointmentStatus(status);
    }

    public Appointment createAppointment(Appointment appointment) {
        if (appointment.getPatient() == null || appointment.getPatient().getPatientId() == null) {
            throw new IllegalArgumentException("patientId is required");
        }
        if (appointment.getDoctor() == null || appointment.getDoctor().getDoctorId() == null) {
            throw new IllegalArgumentException("doctorId is required");
        }

        Patient patient = patientRepository.findById(appointment.getPatient().getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found: " + appointment.getPatient().getPatientId()));

        Doctor doctor = doctorRepository.findById(appointment.getDoctor().getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found: " + appointment.getDoctor().getDoctorId()));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        return appointmentRepository.save(appointment);
    }

    public Appointment updateAppointment(Integer id, Appointment updated) {
        Appointment existing = getAppointmentById(id);
        existing.setAppointmentDate(updated.getAppointmentDate());
        existing.setAppointmentTime(updated.getAppointmentTime());
        existing.setAppointmentStatus(updated.getAppointmentStatus());
        existing.setConsultationRoom(updated.getConsultationRoom());

        if (updated.getPatient() != null && updated.getPatient().getPatientId() != null) {
            Patient patient = patientRepository.findById(updated.getPatient().getPatientId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Patient not found: " + updated.getPatient().getPatientId()));
            existing.setPatient(patient);
        }
        if (updated.getDoctor() != null && updated.getDoctor().getDoctorId() != null) {
            Doctor doctor = doctorRepository.findById(updated.getDoctor().getDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Doctor not found: " + updated.getDoctor().getDoctorId()));
            existing.setDoctor(doctor);
        }
        return appointmentRepository.save(existing);
    }

    public void deleteAppointment(Integer id) {
        Appointment existing = getAppointmentById(id);
        appointmentRepository.delete(existing);
    }
}
