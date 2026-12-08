package com.coriander.sample.designpatterns.domain;

import java.math.BigDecimal;

public record CardPayment(
        String id,
        BigDecimal amount,
        String network,
        boolean international) implements Payment {}
