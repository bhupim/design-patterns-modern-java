package com.coriander.sample.designpatterns.decorator.classic;

import java.math.BigDecimal;

/** The component interface that both the base object and its decorators implement. */
public interface Chargeable {

    String id();

    BigDecimal amount();
}
