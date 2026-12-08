package com.coriander.sample.designpatterns.builder.classic;

import com.coriander.sample.designpatterns.domain.Payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/** Immutable result of the classic builder. Only {@link CheckoutBuilder} can create it. */
public final class Checkout {

    private final String customer;
    private final List<Payment> payments;
    private final String promoCode;
    private final boolean emailReceipt;

    Checkout(String customer, List<Payment> payments, String promoCode, boolean emailReceipt) {
        this.customer = customer;
        this.payments = List.copyOf(payments);
        this.promoCode = promoCode;
        this.emailReceipt = emailReceipt;
    }

    public String customer() {
        return customer;
    }

    public List<Payment> payments() {
        return payments;
    }

    public Optional<String> promoCode() {
        return Optional.ofNullable(promoCode);
    }

    public boolean emailReceipt() {
        return emailReceipt;
    }

    public BigDecimal total() {
        return payments.stream().map(Payment::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
