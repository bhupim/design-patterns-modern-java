package com.coriander.sample.designpatterns.builder;

import com.coriander.sample.designpatterns.builder.classic.CheckoutBuilder;
import com.coriander.sample.designpatterns.builder.modern.Checkout;
import com.coriander.sample.designpatterns.builder.modern.CheckoutSteps;
import com.coriander.sample.designpatterns.domain.Payment;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import static com.coriander.sample.designpatterns.SamplePayments.*;
import static com.coriander.sample.designpatterns.builder.modern.CheckoutSteps.addPayment;
import static com.coriander.sample.designpatterns.builder.modern.CheckoutSteps.emailReceipt;
import static com.coriander.sample.designpatterns.builder.modern.CheckoutSteps.promoCode;
import static org.assertj.core.api.Assertions.assertThat;

class BuilderTest {

    @Test
    void classicBuilderSplitsPaymentAcrossMethods() {
        var checkout = CheckoutBuilder.of("Alice")
            .addPayment(GIFT_CARD)
            .addPayment(CARD)
            .promoCode("FALL25")
            .emailReceipt()
            .build();

        assertThat(checkout.payments()).containsExactly(GIFT_CARD, CARD);
        assertThat(checkout.promoCode()).contains("FALL25");
        assertThat(checkout.emailReceipt()).isTrue();
        assertThat(checkout.total()).isEqualByComparingTo("125.00");
    }

    @Test
    void recordWithUpdateMethods() {
        var checkout = Checkout.empty("Alice")
            .addPayment(GIFT_CARD)
            .addPayment(CARD)
            .withPromoCode("FALL25")
            .withEmailReceipt();

        assertThat(checkout).isEqualTo(
            new Checkout("Alice", List.of(GIFT_CARD, CARD), Optional.of("FALL25"), true));
        assertThat(checkout.total()).isEqualByComparingTo("125.00");
    }

    @Test
    void updatesNeverChangeTheOriginal() {
        var empty = Checkout.empty("Alice");
        empty.addPayment(CARD).withEmailReceipt();

        assertThat(empty.payments()).isEmpty();
        assertThat(empty.emailReceipt()).isFalse();
    }

    @Test
    void compactConstructorCopiesTheIncomingList() {
        var payments = new ArrayList<Payment>(List.of(CARD));
        var checkout = new Checkout("Alice", payments, Optional.empty(), false);

        payments.add(WALLET);

        assertThat(checkout.payments()).containsExactly(CARD);
    }

    @Test
    void stepsAreComposableValues() {
        Function<Checkout, Checkout> steps =
                addPayment(GIFT_CARD)
                    .andThen(addPayment(CARD))
                    .andThen(promoCode("FALL25"))
                    .andThen(emailReceipt());

        var classic = CheckoutBuilder.of("Alice")
            .addPayment(GIFT_CARD).addPayment(CARD).promoCode("FALL25").emailReceipt().build();
        var modern = steps.apply(Checkout.empty("Alice"));

        assertThat(modern.payments()).isEqualTo(classic.payments());
        assertThat(modern.promoCode()).isEqualTo(classic.promoCode());
        assertThat(modern.emailReceipt()).isEqualTo(classic.emailReceipt());
    }

    @Test
    void stepsCanBeAssembledAtRuntime() {
        var fromConfig = new ArrayList<UnaryOperator<Checkout>>();
        fromConfig.add(addPayment(WALLET));
        boolean customerWantsReceipt = true;
        if (customerWantsReceipt) {
            fromConfig.add(emailReceipt());
        }

        var checkout = CheckoutSteps.allOf(fromConfig).apply(Checkout.empty("Bob"));

        assertThat(checkout.payments()).containsExactly(WALLET);
        assertThat(checkout.emailReceipt()).isTrue();
        assertThat(checkout.promoCode()).isEmpty();
    }
}
