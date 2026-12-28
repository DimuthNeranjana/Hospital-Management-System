package com.smartcare.smartcare.service.payment;

import com.smartcare.smartcare.service.PaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CardPayment implements PaymentService {

    @Override
    public boolean makePayment(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            return false;
        }
        return true;
    }
}
