package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;

/** The fee the payment provider charges the merchant. */
public class ProcessingFeeVisitor implements PaymentVisitor<BigDecimal> {

    private static final BigDecimal CARD_RATE = new BigDecimal("0.029");
    private static final BigDecimal INTERNATIONAL_CARD_RATE = new BigDecimal("0.039");
    private static final BigDecimal BANK_TRANSFER_RATE = new BigDecimal("0.005");
    private static final BigDecimal WALLET_RATE = new BigDecimal("0.025");

    @Override
    public BigDecimal visit(CardPayment payment) {
        var rate = payment.international() ? INTERNATIONAL_CARD_RATE : CARD_RATE;
        return payment.amount().multiply(rate);
    }

    @Override
    public BigDecimal visit(BankTransfer payment) {
        return payment.amount().multiply(BANK_TRANSFER_RATE);
    }

    @Override
    public BigDecimal visit(WalletPayment payment) {
        return payment.amount().multiply(WALLET_RATE);
    }

    @Override
    public BigDecimal visit(GiftCardPayment payment) {
        return BigDecimal.ZERO;
    }
}
