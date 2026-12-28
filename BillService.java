package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.Bill;
import com.smartcare.smartcare.entity.PaymentMethod;
import com.smartcare.smartcare.entity.PaymentStatus;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BillService {

    private final BillRepository billRepository;
    private final Map<PaymentMethod, PaymentService> paymentStrategies = new HashMap<>();

    public BillService(BillRepository billRepository,
                       List<PaymentService> paymentServices) {
        this.billRepository = billRepository;
        for (PaymentService strategy : paymentServices) {
            if (strategy instanceof com.smartcare.smartcare.service.payment.CashPayment) {
                paymentStrategies.put(PaymentMethod.CASH, strategy);
            } else if (strategy instanceof com.smartcare.smartcare.service.payment.CardPayment) {
                paymentStrategies.put(PaymentMethod.CREDIT_CARD, strategy);
            } else if (strategy instanceof com.smartcare.smartcare.service.payment.OnlinePayment) {
                paymentStrategies.put(PaymentMethod.BANK_TRANSFER, strategy);
            }
        }
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Integer id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
    }

    public List<Bill> getBillsByStatus(PaymentStatus status) {
        return billRepository.findByPaymentStatus(status);
    }

    public Bill getBillByAppointment(Integer appointmentId) {
        return billRepository.findByAppointment_AppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No bill found for appointment id: " + appointmentId));
    }

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill updateBill(Integer id, Bill updated) {
        Bill existing = getBillById(id);
        existing.setBillDate(updated.getBillDate());
        existing.setTotalAmount(updated.getTotalAmount());
        existing.setPaymentStatus(updated.getPaymentStatus());
        existing.setPaymentMethod(updated.getPaymentMethod());
        existing.setAppointment(updated.getAppointment());
        return billRepository.save(existing);
    }

    public void deleteBill(Integer id) {
        Bill existing = getBillById(id);
        billRepository.delete(existing);
    }

    public Bill makePayment(Integer id) {
        Bill bill = getBillById(id);
        if (bill.getPaymentMethod() == null) {
            throw new IllegalStateException("Payment method not set for bill " + id);
        }
        PaymentService strategy = paymentStrategies.get(bill.getPaymentMethod());
        if (strategy == null) {
            throw new IllegalStateException("No payment strategy for " + bill.getPaymentMethod());
        }
        boolean paid = strategy.makePayment(bill.getTotalAmount());
        bill.setPaymentStatus(paid ? PaymentStatus.Paid : PaymentStatus.Pending);
        return billRepository.save(bill);
    }
}
