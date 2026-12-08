package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GiftCardPayment(String id, BigDecimal amount, String cardNumber, LocalDate expiresOn) implements Payment {

    @Override
    public <R> R accept(PaymentVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
