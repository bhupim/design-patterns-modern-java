package com.coriander.sample.designpatterns.domain;

import java.math.BigDecimal;

/**
 * The running example: a closed set of payment shapes.
 * A single currency is assumed throughout to keep the examples focused.
 */
public sealed interface Payment
        permits CardPayment, BankTransfer, WalletPayment, GiftCardPayment {

    String id();

    BigDecimal amount();
}
