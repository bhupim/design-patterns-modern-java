package com.coriander.sample.designpatterns.visitor;

import com.coriander.sample.designpatterns.visitor.classic.ExpiryCheckVisitor;
import com.coriander.sample.designpatterns.visitor.classic.ProcessingFeeVisitor;
import com.coriander.sample.designpatterns.visitor.modern.PaymentOperations;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static com.coriander.sample.designpatterns.SamplePayments.*;
import static org.assertj.core.api.Assertions.assertThat;

class VisitorTest {

    private static final List<com.coriander.sample.designpatterns.domain.Payment> MODERN =
        List.of(CARD, INTERNATIONAL_CARD, TRANSFER, WALLET, GIFT_CARD, EXPIRED_GIFT_CARD);

    /** The classic visitor needs its own hierarchy with accept(), so we mirror the sample values. */
    private static final List<com.coriander.sample.designpatterns.visitor.classic.Payment> CLASSIC = List.of(
        new com.coriander.sample.designpatterns.visitor.classic.CardPayment("pay-1", new BigDecimal("100.00"), "VISA", false),
        new com.coriander.sample.designpatterns.visitor.classic.CardPayment("pay-2", new BigDecimal("250.00"), "MASTERCARD", true),
        new com.coriander.sample.designpatterns.visitor.classic.BankTransfer("pay-3", new BigDecimal("1200.00"), "000123456789", "021000021", 2),
        new com.coriander.sample.designpatterns.visitor.classic.WalletPayment("pay-4", new BigDecimal("45.50"), "APPLE_PAY", "acc-42"),
        new com.coriander.sample.designpatterns.visitor.classic.GiftCardPayment("pay-5", new BigDecimal("25.00"), "GC-0001", LocalDate.of(2027, 1, 31)),
        new com.coriander.sample.designpatterns.visitor.classic.GiftCardPayment("pay-6", new BigDecimal("10.00"), "GC-0002", LocalDate.of(2026, 6, 30)));

    @Test
    void processingFeePerPaymentType() {
        var fee = PaymentOperations.processingFee;

        assertThat(fee.apply(CARD)).isEqualByComparingTo("2.90");
        assertThat(fee.apply(INTERNATIONAL_CARD)).isEqualByComparingTo("9.75");
        assertThat(fee.apply(TRANSFER)).isEqualByComparingTo("6.00");
        assertThat(fee.apply(WALLET)).isEqualByComparingTo("1.1375");
        assertThat(fee.apply(GIFT_CARD)).isEqualByComparingTo("0");
    }

    @Test
    void expiryCheckUsesRecordPatternWithGuard() {
        var check = PaymentOperations.expiryCheck(TODAY);

        assertThat(check.apply(GIFT_CARD)).isEqualTo("valid");
        assertThat(check.apply(EXPIRED_GIFT_CARD)).isEqualTo("expired");
        assertThat(check.apply(CARD)).isEqualTo("not applicable");
    }

    @Test
    void classicVisitorsAgreeWithPatternMatching() {
        var feeVisitor = new ProcessingFeeVisitor();
        var expiryVisitor = new ExpiryCheckVisitor(TODAY);
        var expiryCheck = PaymentOperations.expiryCheck(TODAY);

        for (int i = 0; i < MODERN.size(); i++) {
            assertThat(CLASSIC.get(i).accept(feeVisitor))
                .isEqualByComparingTo(PaymentOperations.processingFee.apply(MODERN.get(i)));
            assertThat(CLASSIC.get(i).accept(expiryVisitor))
                .isEqualTo(expiryCheck.apply(MODERN.get(i)));
        }
    }
}
