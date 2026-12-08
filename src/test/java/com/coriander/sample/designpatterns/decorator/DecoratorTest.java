package com.coriander.sample.designpatterns.decorator;

import com.coriander.sample.designpatterns.decorator.classic.BaseCharge;
import com.coriander.sample.designpatterns.decorator.classic.PromoDiscount;
import com.coriander.sample.designpatterns.decorator.classic.Surcharged;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static com.coriander.sample.designpatterns.SamplePayments.*;
import static com.coriander.sample.designpatterns.decorator.modern.PaymentAdjustments.PROMO_DISCOUNT;
import static com.coriander.sample.designpatterns.decorator.modern.PaymentAdjustments.SURCHARGED;
import static com.coriander.sample.designpatterns.decorator.modern.PaymentAdjustments.withAmount;
import static org.assertj.core.api.Assertions.assertThat;

class DecoratorTest {

    @Test
    void classicDecoratorsWrapAndAddBehaviour() {
        var charge = new Surcharged(new PromoDiscount(new BaseCharge(CARD)), new BigDecimal("0.029"));

        assertThat(charge.id()).isEqualTo(CARD.id());
        assertThat(charge.amount()).isEqualByComparingTo("92.61"); // 100 * 0.90 * 1.029
    }

    @Test
    void modernAdjustmentsTransformTheValue() {
        Payment updated = PROMO_DISCOUNT
                .andThen(SURCHARGED)
                .apply(CARD);

        assertThat(updated.amount()).isEqualByComparingTo("92.61");
    }

    @Test
    void transformationKeepsTheConcreteTypeAndOtherFields() {
        var updated = SURCHARGED.apply(INTERNATIONAL_CARD);

        assertThat(updated).isInstanceOf(CardPayment.class);
        var card = (CardPayment) updated;
        assertThat(card.network()).isEqualTo("MASTERCARD");
        assertThat(card.international()).isTrue();
        assertThat(card.amount()).isEqualByComparingTo("259.75"); // 250 + 3.9% fee
    }

    @Test
    void surchargeDependsOnThePaymentType() {
        // The modern version picks the rate from the payment itself; the wrapper had to be told.
        assertThat(SURCHARGED.apply(GIFT_CARD).amount()).isEqualByComparingTo("25.00");
        assertThat(SURCHARGED.apply(TRANSFER).amount()).isEqualByComparingTo("1206.00");
    }

    @Test
    void withAmountChangesOnlyTheAmount() {
        assertThat(withAmount(WALLET, BigDecimal.ONE))
            .isEqualTo(new com.coriander.sample.designpatterns.domain.WalletPayment("pay-4", BigDecimal.ONE, "APPLE_PAY", "acc-42"));
    }
}
