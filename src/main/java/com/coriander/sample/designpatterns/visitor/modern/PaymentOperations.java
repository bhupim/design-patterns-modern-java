package com.coriander.sample.designpatterns.visitor.modern;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.domain.WalletPayment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.function.Function;

/**
 * Operations on the sealed {@link Payment} hierarchy, written as exhaustive switches.
 * No {@code accept}, no visitor interface, no double dispatch and no {@code default}:
 * adding a new payment type makes every switch below fail to compile until it is handled.
 */
public final class PaymentOperations {

    private PaymentOperations() {}

    /** The fee the payment provider charges the merchant. */
    public static final Function<Payment, BigDecimal> processingFee =
            payment -> switch (payment) {

                case CardPayment(_, BigDecimal amount, _, boolean international) when international ->
                    amount.multiply(new BigDecimal("0.039"));

                case CardPayment card ->
                    card.amount().multiply(new BigDecimal("0.029"));

                case BankTransfer transfer ->
                    transfer.amount().multiply(new BigDecimal("0.005"));

                case WalletPayment wallet ->
                    wallet.amount().multiply(new BigDecimal("0.025"));

                case GiftCardPayment _ ->
                    BigDecimal.ZERO;
            };

    /**
     * Record patterns look inside the data, guards branch on what they find.
     * The reference date is a parameter, so this returns a function rather than being one.
     */
    public static Function<Payment, String> expiryCheck(LocalDate today) {
        return payment -> switch (payment) {

            case GiftCardPayment(_, _, _, LocalDate expiresOn) when expiresOn.isBefore(today) ->
                "expired";

            case GiftCardPayment _ ->
                "valid";

            case CardPayment _, BankTransfer _, WalletPayment _ ->
                "not applicable";
        };
    }
}
