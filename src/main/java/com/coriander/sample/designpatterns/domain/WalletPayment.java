package com.coriander.sample.designpatterns.domain;

import java.math.BigDecimal;

public record WalletPayment(
        String id,
        BigDecimal amount,
        String provider,
        String accountId) implements Payment {}
