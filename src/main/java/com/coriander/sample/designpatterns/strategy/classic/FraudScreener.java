package com.coriander.sample.designpatterns.strategy.classic;

import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

/** The context object whose only job is to hold the current strategy. */
public class FraudScreener {

    private FraudScreeningStrategy strategy;

    public FraudScreener(FraudScreeningStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FraudScreeningStrategy strategy) {
        this.strategy = strategy;
    }

    public RiskDecision screen(Payment payment) {
        return strategy.screen(payment);
    }
}
