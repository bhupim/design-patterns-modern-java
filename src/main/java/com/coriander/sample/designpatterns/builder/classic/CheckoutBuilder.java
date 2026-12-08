package com.coriander.sample.designpatterns.builder.classic;

import com.coriander.sample.designpatterns.domain.Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Classic mutable Builder. One checkout can be paid with several payment methods (split tender). */
public final class CheckoutBuilder {

    private final String customer;
    private final List<Payment> payments = new ArrayList<>();
    private String promoCode;
    private boolean emailReceipt;

    private CheckoutBuilder(String customer) {
        this.customer = Objects.requireNonNull(customer);
    }

    public static CheckoutBuilder of(String customer) {
        return new CheckoutBuilder(customer);
    }

    public CheckoutBuilder addPayment(Payment payment) {
        payments.add(Objects.requireNonNull(payment));
        return this;
    }

    public CheckoutBuilder promoCode(String code) {
        this.promoCode = Objects.requireNonNull(code);
        return this;
    }

    public CheckoutBuilder emailReceipt() {
        this.emailReceipt = true;
        return this;
    }

    public Checkout build() {
        return new Checkout(customer, payments, promoCode, emailReceipt);
    }
}
