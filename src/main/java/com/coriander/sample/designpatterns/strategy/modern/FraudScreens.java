package com.coriander.sample.designpatterns.strategy.modern;

import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

import java.math.BigDecimal;
import java.util.function.Function;

import static com.coriander.sample.designpatterns.strategy.RiskDecision.APPROVE;
import static com.coriander.sample.designpatterns.strategy.RiskDecision.DECLINE;
import static com.coriander.sample.designpatterns.strategy.RiskDecision.REVIEW;

/**
 * A stateless, single-operation strategy is just a function. No interface, no context
 * class, no {@code setStrategy()}: the screening rule is a value we pass around.
 *
 * <p>Rules that need memory, such as a velocity check ("three payments from this card in
 * five minutes"), have state and are better modeled as objects.
 */
public final class FraudScreens {

    private FraudScreens() {}

    public static final Function<Payment, RiskDecision> STANDARD =
            payment -> payment.amount().compareTo(new BigDecimal("10000")) > 0 ? DECLINE : APPROVE;

    public static final Function<Payment, RiskDecision> STRICT =
            payment -> {
                if (payment.amount().compareTo(new BigDecimal("2000")) > 0) {
                    return DECLINE;
                }
                return payment instanceof CardPayment card && card.international() ? REVIEW : APPROVE;
            };

    /** Builds a new screen from an existing one: escalates approvals at or above the threshold. */
    public static Function<Payment, RiskDecision> reviewOver(
            BigDecimal threshold,
            Function<Payment, RiskDecision> otherwise) {

        return payment -> {
            var decision = otherwise.apply(payment);
            return decision == APPROVE && payment.amount().compareTo(threshold) >= 0
                ? REVIEW
                : decision;
        };
    }
}
