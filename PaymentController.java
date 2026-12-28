package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.Bill;
import com.smartcare.smartcare.entity.PaymentStatus;
import com.smartcare.smartcare.repository.BillRepository;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final BillRepository billRepository;

    public PaymentController(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @GetMapping
    public List<Bill> getAllPayments() {
        return billRepository.findAll();
    }

    @GetMapping("/by_status/{status}")
    public List<Bill> getPaymentsByStatus(@PathVariable PaymentStatus status) {
        return billRepository.findByPaymentStatus(status);
    }

    @GetMapping("/{id}")
    public Bill getPaymentById(@PathVariable Integer id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
    }


    @GetMapping("/summary")
    public Map<String, BigDecimal> getPaymentSummary() {
        BigDecimal totalPaid = BigDecimal.ZERO;
        BigDecimal totalOutstanding = BigDecimal.ZERO;
        for (Bill b : billRepository.findAll()) {
            if (b.getPaymentStatus() == PaymentStatus.Paid) {
                totalPaid = totalPaid.add(b.getTotalAmount());
            } else {
                totalOutstanding = totalOutstanding.add(b.getTotalAmount());
            }
        }
        return Map.of("totalPaid", totalPaid, "totalOutstanding", totalOutstanding);
    }
}

