package com.coriander.sample.designpatterns.builder.modern;

import com.coriander.sample.designpatterns.domain.Payment;

import java.util.List;
import java.util.function.UnaryOperator;

/** Each construction step as a value, so steps can be stored, reused or assembled dynamically. */
public final class CheckoutSteps {

    private CheckoutSteps() {}

    public static UnaryOperator<Checkout> addPayment(Payment payment) {
        return checkout -> checkout.addPayment(payment);
    }

    public static UnaryOperator<Checkout> promoCode(String code) {
        return checkout -> checkout.withPromoCode(code);
    }

    public static UnaryOperator<Checkout> emailReceipt() {
        return Checkout::withEmailReceipt;
    }

    /** Combines steps built at runtime, for example from configuration or user input. */
    public static UnaryOperator<Checkout> allOf(List<UnaryOperator<Checkout>> steps) {
        return checkout -> {
            var result = checkout;
            for (var step : steps) {
                result = step.apply(result);
            }
            return result;
        };
    }
}
