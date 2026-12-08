package com.coriander.sample.designpatterns.decorator.classic;

import java.math.BigDecimal;

/**
 * Passes the processing fee on to the customer. The wrapper only sees a {@link Chargeable},
 * not the concrete payment type, so the caller has to supply the rate.
 */
public class Surcharged extends ChargeDecorator {

    private final BigDecimal rate;

    public Surcharged(Chargeable inner, BigDecimal rate) {
        super(inner);
        this.rate = rate;
    }

    @Override
    public BigDecimal amount() {
        return inner.amount().add(inner.amount().multiply(rate));
    }
}
