package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;

public record WalletPayment(String id, BigDecimal amount, String provider, String accountId) implements Payment {

    @Override
    public <R> R accept(PaymentVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
