package com.smartcare.smartcare.service;

import java.math.BigDecimal;

/**
 * Strategy interface for the three payment methods shown in the updated UML
 * (CashPayment, CardPayment, OnlinePayment). Bill.makePayment(...) delegates
 * to an implementation of this interface selected by the bill's paymentMethod.
 */
public interface PaymentService {
    boolean makePayment(BigDecimal amount);
}
