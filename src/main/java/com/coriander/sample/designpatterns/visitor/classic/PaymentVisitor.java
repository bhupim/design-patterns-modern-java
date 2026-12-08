package com.coriander.sample.designpatterns.visitor.classic;

public interface PaymentVisitor<R> {

    R visit(CardPayment payment);

    R visit(BankTransfer payment);

    R visit(WalletPayment payment);

    R visit(GiftCardPayment payment);
}
