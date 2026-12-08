package com.coriander.sample.designpatterns.decorator.modern;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.domain.WalletPayment;

import java.math.BigDecimal;
import java.util.function.UnaryOperator;

import static com.coriander.sample.designpatterns.visitor.modern.PaymentOperations.processingFee;

/**
 * Value transformations instead of wrappers: each adjustment takes a payment and
 * returns a new payment of the same concrete type.
 */
public final class PaymentAdjustments {

    private PaymentAdjustments() {}

    /** Records have no {@code copy} yet (JEP 468 is not in Java 25), so we write this once. */
    public static Payment withAmount(Payment payment, BigDecimal amount) {
        return switch (payment) {
            case CardPayment c ->
                new CardPayment(c.id(), amount, c.network(), c.international());

            case BankTransfer b ->
                new BankTransfer(b.id(), amount, b.accountNumber(), b.wireCode(), b.settlementDays());

            case WalletPayment w ->
                new WalletPayment(w.id(), amount, w.provider(), w.accountId());

            case GiftCardPayment g ->
                new GiftCardPayment(g.id(), amount, g.cardNumber(), g.expiresOn());
        };
    }

    public static final UnaryOperator<Payment> PROMO_DISCOUNT =
            payment -> withAmount(payment, payment.amount().multiply(new BigDecimal("0.90")));

    public static final UnaryOperator<Payment> SURCHARGED =
            payment -> withAmount(payment, payment.amount().add(processingFee.apply(payment)));
}
