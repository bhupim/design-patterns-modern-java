package com.coriander.sample.designpatterns;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.GiftCardPayment;
import com.coriander.sample.designpatterns.domain.WalletPayment;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Shared sample values used across the pattern tests. */
public final class SamplePayments {

    private SamplePayments() {}

    public static final LocalDate TODAY = LocalDate.of(2026, 12, 7);

    public static final CardPayment CARD =
            new CardPayment("pay-1", new BigDecimal("100.00"), "VISA", false);

    public static final CardPayment INTERNATIONAL_CARD =
            new CardPayment("pay-2", new BigDecimal("250.00"), "MASTERCARD", true);

    public static final BankTransfer TRANSFER =
            new BankTransfer("pay-3", new BigDecimal("1200.00"), "000123456789", "021000021", 2);

    public static final WalletPayment WALLET =
            new WalletPayment("pay-4", new BigDecimal("45.50"), "APPLE_PAY", "acc-42");

    public static final GiftCardPayment GIFT_CARD =
            new GiftCardPayment("pay-5", new BigDecimal("25.00"), "GC-0001", LocalDate.of(2027, 1, 31));

    public static final GiftCardPayment EXPIRED_GIFT_CARD =
            new GiftCardPayment("pay-6", new BigDecimal("10.00"), "GC-0002", LocalDate.of(2026, 6, 30));
}
