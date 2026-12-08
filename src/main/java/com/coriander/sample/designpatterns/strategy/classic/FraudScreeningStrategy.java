package com.coriander.sample.designpatterns.strategy.classic;

import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.RiskDecision;

/** Classic Strategy: one interface, one method, several implementations. */
public interface FraudScreeningStrategy {

    RiskDecision screen(Payment payment);
}
