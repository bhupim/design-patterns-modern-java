package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;

public record BankTransfer(String id, BigDecimal amount, String accountNumber, String wireCode, int settlementDays) implements Payment {

    @Override
    public <R> R accept(PaymentVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
