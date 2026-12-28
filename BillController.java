package com.smartcare.smartcare.controller;

import com.smartcare.smartcare.entity.Bill;
import com.smartcare.smartcare.entity.PaymentStatus;
import com.smartcare.smartcare.service.BillService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Integer id) {
        return billService.getBillById(id);
    }

    @GetMapping("/by_status")
    public List<Bill> getBillsByStatus(@RequestParam PaymentStatus status) {
        return billService.getBillsByStatus(status);
    }

    @GetMapping("/by_appointment/{appointmentId}")
    public Bill getBillByAppointment(@PathVariable Integer appointmentId) {
        return billService.getBillByAppointment(appointmentId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Bill createBill(@RequestBody Bill bill) {
        return billService.createBill(bill);
    }

    @PutMapping("/{id}")
    public Bill updateBill(@PathVariable Integer id, @RequestBody Bill updated) {
        return billService.updateBill(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Integer id) {
        billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/pay")
    public Bill makePayment(@PathVariable Integer id) {
        return billService.makePayment(id);
    }
}
