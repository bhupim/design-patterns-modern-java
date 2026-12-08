package com.coriander.sample.designpatterns.strategy.classic;

import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

import java.math.BigDecimal;

/**
 * Composition the classic way: a strategy that wraps another strategy and escalates
 * approvals at or above a threshold to manual review. A decline is never downgraded.
 */
public class ReviewOverScreening implements FraudScreeningStrategy {

    private final BigDecimal threshold;
    private final FraudScreeningStrategy otherwise;

    public ReviewOverScreening(BigDecimal threshold, FraudScreeningStrategy otherwise) {
        this.threshold = threshold;
        this.otherwise = otherwise;
    }

    @Override
    public RiskDecision screen(Payment payment) {
        var decision = otherwise.screen(payment);
        return decision == RiskDecision.APPROVE && payment.amount().compareTo(threshold) >= 0
            ? RiskDecision.REVIEW
            : decision;
    }
}
