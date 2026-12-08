package com.coriander.sample.designpatterns.factory.modern;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.WalletPayment;
import com.coriander.sample.designpatterns.factory.classic.PaymentFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class PaymentMethodTest {

    private static final BigDecimal AMOUNT = new BigDecimal("49.99");

    @Test
    void createsEveryPaymentType() {
        assertThat(PaymentMethod.CARD.create(new PaymentData("p1", AMOUNT, List.of("VISA", "true"))))
            .isEqualTo(new CardPayment("p1", AMOUNT, "VISA", true));
        assertThat(PaymentMethod.BANK_TRANSFER.create(new PaymentData("p2", AMOUNT, List.of("ACC-1", "WIRE-1", "1"))))
            .isEqualTo(new BankTransfer("p2", AMOUNT, "ACC-1", "WIRE-1", 1));
        assertThat(PaymentMethod.WALLET.create(new PaymentData("p3", AMOUNT, List.of("APPLE_PAY", "acc-1"))))
            .isEqualTo(new WalletPayment("p3", AMOUNT, "APPLE_PAY", "acc-1"));
        assertThat(PaymentMethod.GIFT_CARD.create(new PaymentData("p4", AMOUNT, List.of("GC-1", "2027-01-31"))))
            .isEqualTo(new GiftCardPayment("p4", AMOUNT, "GC-1", LocalDate.of(2027, 1, 31)));
    }

    private static final Map<PaymentMethod, List<String>> EXTRA = Map.of(
        PaymentMethod.CARD, List.of("VISA", "false"),
        PaymentMethod.BANK_TRANSFER, List.of("ACC-9", "WIRE-9", "3"),
        PaymentMethod.WALLET, List.of("GOOGLE_PAY", "acc-9"),
        PaymentMethod.GIFT_CARD, List.of("GC-9", "2026-12-31"));

    @ParameterizedTest
    @EnumSource(PaymentMethod.class)
    void agreesWithTheClassicFactory(PaymentMethod method) {
        var extra = EXTRA.get(method);
        var classicMethod = com.coriander.sample.designpatterns.factory.classic.PaymentMethod.valueOf(method.name());

        var modern = method.create(new PaymentData("p", AMOUNT, extra));
        var classic = PaymentFactory.create(classicMethod, "p", AMOUNT, extra.toArray(String[]::new));

        assertThat(modern).isEqualTo(classic);
    }
}
