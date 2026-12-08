package com.coriander.sample.designpatterns.strategy;

import com.coriander.sample.designpatterns.domain.CardPayment;
import com.coriander.sample.designpatterns.domain.Payment;
import com.coriander.sample.designpatterns.strategy.classic.FraudScreener;
import com.coriander.sample.designpatterns.strategy.classic.ReviewOverScreening;
import com.coriander.sample.designpatterns.strategy.classic.StandardScreening;
import com.coriander.sample.designpatterns.strategy.classic.StrictScreening;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static com.coriander.sample.designpatterns.SamplePayments.*;
import static com.coriander.sample.designpatterns.strategy.RiskDecision.APPROVE;
import static com.coriander.sample.designpatterns.strategy.RiskDecision.DECLINE;
import static com.coriander.sample.designpatterns.strategy.RiskDecision.REVIEW;
import static com.coriander.sample.designpatterns.strategy.modern.FraudScreens.STANDARD;
import static com.coriander.sample.designpatterns.strategy.modern.FraudScreens.STRICT;
import static com.coriander.sample.designpatterns.strategy.modern.FraudScreens.reviewOver;
import static org.assertj.core.api.Assertions.assertThat;

class StrategyTest {

    private static final CardPayment LARGE_CARD =
        new CardPayment("pay-7", new BigDecimal("12000.00"), "AMEX", false);

    private static final List<Payment> ALL =
        List.of(CARD, INTERNATIONAL_CARD, TRANSFER, WALLET, GIFT_CARD, LARGE_CARD);

    @Test
    void classicContextSwapsStrategies() {
        var screener = new FraudScreener(new StandardScreening());
        assertThat(screener.screen(INTERNATIONAL_CARD)).isEqualTo(APPROVE);

        screener.setStrategy(new StrictScreening());
        assertThat(screener.screen(INTERNATIONAL_CARD)).isEqualTo(REVIEW);
    }

    @Test
    void strategiesAreJustFunctions() {
        assertThat(STANDARD.apply(INTERNATIONAL_CARD)).isEqualTo(APPROVE);
        assertThat(STRICT.apply(INTERNATIONAL_CARD)).isEqualTo(REVIEW);
        assertThat(STRICT.apply(TRANSFER)).isEqualTo(APPROVE);
        assertThat(STANDARD.apply(LARGE_CARD)).isEqualTo(DECLINE);
    }

    @Test
    void reviewOverEscalatesApprovalsButNeverDowngradesADecline() {
        var screen = reviewOver(new BigDecimal("1000"), STANDARD);

        assertThat(screen.apply(CARD)).isEqualTo(APPROVE);
        assertThat(screen.apply(TRANSFER)).isEqualTo(REVIEW);
        assertThat(screen.apply(LARGE_CARD)).isEqualTo(DECLINE);
    }

    @Test
    void classicAndModernAgree() {
        var threshold = new BigDecimal("1000");
        var classic = new ReviewOverScreening(threshold, new StrictScreening());
        var modern = reviewOver(threshold, STRICT);

        for (var payment : ALL) {
            assertThat(modern.apply(payment)).as(payment.id()).isEqualTo(classic.screen(payment));
            assertThat(STANDARD.apply(payment)).isEqualTo(new StandardScreening().screen(payment));
        }
    }
}
