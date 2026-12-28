package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Bill;
import com.smartcare.smartcare.entity.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BillRepository extends JpaRepository<Bill, Integer> {
    List<Bill> findByPaymentStatus(PaymentStatus status);
    Optional<Bill> findByAppointment_AppointmentId(Integer appointmentId);
}
