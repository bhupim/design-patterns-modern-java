package com.coriander.sample.designpatterns.domain;

import java.math.BigDecimal;

public record BankTransfer(
        String id,
        BigDecimal amount,
        String accountNumber,
        String wireCode,
        int settlementDays) implements Payment {}
