package com.coriander.sample.designpatterns.decorator.classic;

import java.math.BigDecimal;

/** Takes 10% off the wrapped amount. */
public class PromoDiscount extends ChargeDecorator {

    private static final BigDecimal FACTOR = new BigDecimal("0.90");

    public PromoDiscount(Chargeable inner) {
        super(inner);
    }

    @Override
    public BigDecimal amount() {
        return inner.amount().multiply(FACTOR);
    }
}
