package com.coriander.sample.designpatterns.strategy.classic;

import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

import java.math.BigDecimal;

/** Declines anything above 2,000 and sends international cards to manual review. */
public class StrictScreening implements FraudScreeningStrategy {

    private static final BigDecimal LIMIT = new BigDecimal("2000");

    @Override
    public RiskDecision screen(Payment payment) {
        if (payment.amount().compareTo(LIMIT) > 0) {
            return RiskDecision.DECLINE;
        }
        if (payment instanceof CardPayment card && card.international()) {
            return RiskDecision.REVIEW;
        }
        return RiskDecision.APPROVE;
    }
}
