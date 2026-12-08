package com.coriander.sample.designpatterns.factory.classic;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.WalletPayment;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PaymentFactoryTest {

    private static final BigDecimal AMOUNT = new BigDecimal("49.99");

    @Test
    void createsEveryPaymentType() {
        assertThat(PaymentFactory.create(PaymentMethod.CARD, "p1", AMOUNT, "VISA", "true"))
            .isEqualTo(new CardPayment("p1", AMOUNT, "VISA", true));
        assertThat(PaymentFactory.create(PaymentMethod.BANK_TRANSFER, "p2", AMOUNT, "ACC-1", "WIRE-1", "1"))
            .isEqualTo(new BankTransfer("p2", AMOUNT, "ACC-1", "WIRE-1", 1));
        assertThat(PaymentFactory.create(PaymentMethod.WALLET, "p3", AMOUNT, "APPLE_PAY", "acc-1"))
            .isEqualTo(new WalletPayment("p3", AMOUNT, "APPLE_PAY", "acc-1"));
        assertThat(PaymentFactory.create(PaymentMethod.GIFT_CARD, "p4", AMOUNT, "GC-1", "2027-01-31"))
            .isEqualTo(new GiftCardPayment("p4", AMOUNT, "GC-1", LocalDate.of(2027, 1, 31)));
    }
}
