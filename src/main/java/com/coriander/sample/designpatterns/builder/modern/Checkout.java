package com.coriander.sample.designpatterns.builder.modern;

import com.coriander.sample.designpatterns.domain.Payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/** Immutable data with update methods: each one returns a new checkout. */
public record Checkout(
        String customer,
        List<Payment> payments,
        Optional<String> promoCode,
        boolean emailReceipt) {

    public Checkout {
        Objects.requireNonNull(customer);
        Objects.requireNonNull(promoCode);
        // Defensive copy: callers cannot change the checkout through a list they still hold.
        payments = List.copyOf(payments);
    }

    public static Checkout empty(String customer) {
        return new Checkout(customer, List.of(), Optional.empty(), false);
    }

    public Checkout addPayment(Payment payment) {
        var updatedPayments = Stream.concat(payments.stream(), Stream.of(payment))
            .toList();

        return new Checkout(customer, updatedPayments, promoCode, emailReceipt);
    }

    public Checkout withPromoCode(String code) {
        return new Checkout(customer, payments, Optional.of(code), emailReceipt);
    }

    public Checkout withEmailReceipt() {
        return new Checkout(customer, payments, promoCode, true);
    }

    public BigDecimal total() {
        return payments.stream().map(Payment::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
