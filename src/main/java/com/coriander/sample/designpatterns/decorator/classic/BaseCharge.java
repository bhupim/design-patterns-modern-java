package com.coriander.sample.designpatterns.decorator.classic;

import com.coriander.sample.designpatterns.domain.Payment;

import java.math.BigDecimal;

/** Adapts a domain payment to the component interface so it can be wrapped. */
public class BaseCharge implements Chargeable {

    private final Payment payment;

    public BaseCharge(Payment payment) {
        this.payment = payment;
    }

    @Override
    public String id() {
        return payment.id();
    }

    @Override
    public BigDecimal amount() {
        return payment.amount();
    }
}
