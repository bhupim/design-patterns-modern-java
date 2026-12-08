package com.coriander.sample.designpatterns.factory.modern;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.domain.WalletPayment;

import java.time.LocalDate;
import java.util.function.Function;

/**
 * Each creation rule lives next to the method it belongs to. There is no
 * {@code PaymentCreator} interface: a creator is just a {@code Function<PaymentData, Payment>}.
 */
public enum PaymentMethod {

    CARD(data -> new CardPayment(
        data.id(),
        data.amount(),
        data.extra().get(0),
        Boolean.parseBoolean(data.extra().get(1)))),

    BANK_TRANSFER(data -> new BankTransfer(
        data.id(),
        data.amount(),
        data.extra().get(0),
        data.extra().get(1),
        Integer.parseInt(data.extra().get(2)))),

    WALLET(data -> new WalletPayment(
        data.id(),
        data.amount(),
        data.extra().get(0),
        data.extra().get(1))),

    GIFT_CARD(data -> new GiftCardPayment(
        data.id(),
        data.amount(),
        data.extra().get(0),
        LocalDate.parse(data.extra().get(1))));

    private final Function<PaymentData, Payment> creator;

    PaymentMethod(Function<PaymentData, Payment> creator) {
        this.creator = creator;
    }

    public Payment create(PaymentData data) {
        return creator.apply(data);
    }
}
