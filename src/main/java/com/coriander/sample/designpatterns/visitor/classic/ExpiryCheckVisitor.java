package com.coriander.sample.designpatterns.visitor.classic;

import java.time.LocalDate;

/** Every new operation is a new visitor class, here one that carries a reference date. */
public class ExpiryCheckVisitor implements PaymentVisitor<String> {

    private final LocalDate today;

    public ExpiryCheckVisitor(LocalDate today) {
        this.today = today;
    }

    @Override
    public String visit(CardPayment payment) {
        return "not applicable";
    }

    @Override
    public String visit(BankTransfer payment) {
        return "not applicable";
    }

    @Override
    public String visit(WalletPayment payment) {
        return "not applicable";
    }

    @Override
    public String visit(GiftCardPayment payment) {
        return payment.expiresOn().isBefore(today) ? "expired" : "valid";
    }
}
