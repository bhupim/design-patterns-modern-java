package com.coriander.sample.designpatterns.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GiftCardPayment(
        String id,
        BigDecimal amount,
        String cardNumber,
        LocalDate expiresOn) implements Payment {}
