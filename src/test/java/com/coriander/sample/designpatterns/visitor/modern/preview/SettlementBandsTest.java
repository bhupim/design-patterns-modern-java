package com.coriander.sample.designpatterns.visitor.modern.preview;

import com.coriander.sample.designpatterns.domain.BankTransfer;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class SettlementBandsTest {

    @ParameterizedTest
    @CsvSource({
        "0, instant",
        "1, next day",
        "2, standard",
        "4, standard",
        "5, slow",
        "30, slow"
    })
    void mapsSettlementDaysToBands(int days, String expected) {
        var transfer = new BankTransfer("t", BigDecimal.TEN, "ACC-1", "WIRE-1", days);

        assertThat(SettlementBands.settlementBand(transfer)).isEqualTo(expected);
    }
}
