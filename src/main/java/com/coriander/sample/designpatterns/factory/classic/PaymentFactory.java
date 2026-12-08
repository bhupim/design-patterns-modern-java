package com.coriander.sample.designpatterns.factory.classic;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.domain.WalletPayment;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Classic Factory: one central method that knows about every concrete payment type.
 * Every new payment type adds another branch here.
 */
public final class PaymentFactory {

    private PaymentFactory() {}

    public static Payment create(
            PaymentMethod method,
            String id,
            BigDecimal amount,
            String... extra) {

        return switch (method) {
            case CARD ->
                new CardPayment(id, amount, extra[0], Boolean.parseBoolean(extra[1]));

            case BANK_TRANSFER ->
                new BankTransfer(id, amount, extra[0], extra[1], Integer.parseInt(extra[2]));

            case WALLET ->
                new WalletPayment(id, amount, extra[0], extra[1]);

            case GIFT_CARD ->
                new GiftCardPayment(id, amount, extra[0], LocalDate.parse(extra[1]));
        };
    }
}
