package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Appointment;
import com.smartcare.smartcare.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    List<Appointment> findByPatient_PatientId(Integer patientId);
    List<Appointment> findByDoctor_DoctorId(Integer doctorId);
    List<Appointment> findByAppointmentStatus(AppointmentStatus status);
    List<Appointment> findByAppointmentDate(LocalDate date);
}
