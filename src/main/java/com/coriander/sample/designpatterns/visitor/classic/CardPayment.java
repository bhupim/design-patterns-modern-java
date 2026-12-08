package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;

public record CardPayment(String id, BigDecimal amount, String network, boolean international) implements Payment {

    @Override
    public <R> R accept(PaymentVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
