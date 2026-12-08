package com.coriander.sample.designpatterns.visitor.classic;

import java.math.BigDecimal;

/**
 * Classic Visitor needs its own hierarchy: every element must expose {@code accept}
 * so that the visitor can be dispatched on the element's concrete type.
 * Note that this interface does not need to be sealed.
 */
public interface Payment {

    String id();

    BigDecimal amount();

    <R> R accept(PaymentVisitor<R> visitor);
}
