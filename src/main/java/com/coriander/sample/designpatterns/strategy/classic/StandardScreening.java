package com.coriander.sample.designpatterns.strategy.classic;

import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

import java.math.BigDecimal;

/** Declines anything above 10,000 and approves the rest. */
public class StandardScreening implements FraudScreeningStrategy {

    private static final BigDecimal LIMIT = new BigDecimal("10000");

    @Override
    public RiskDecision screen(Payment payment) {
        return payment.amount().compareTo(LIMIT) > 0 ? RiskDecision.DECLINE : RiskDecision.APPROVE;
    }
}
