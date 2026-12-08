package com.coriander.sample.designpatterns.factory.modern;

import java.math.BigDecimal;
import java.util.List;

/**
 * Raw checkout input. {@code extra} is deliberately crude (stringly typed) to keep
 * the example short; real code would give each method its own typed input.
 */
public record PaymentData(
        String id,
        BigDecimal amount,
        List<String> extra) {

    public PaymentData {
        extra = List.copyOf(extra);
    }
}
