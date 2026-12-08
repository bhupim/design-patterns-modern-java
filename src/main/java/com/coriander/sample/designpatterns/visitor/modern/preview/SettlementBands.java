package com.coriander.sample.designpatterns.visitor.modern.preview;

import com.coriander.sample.designpatterns.domain.BankTransfer;

/**
 * Uses primitive types in patterns, a <b>preview</b> feature in Java 25 (JEP 507).
 * Compiling and running this class requires {@code --enable-preview} (configured in the pom).
 * It is isolated here so it is easy to drop or promote once the feature is final.
 */
public final class SettlementBands {

    private SettlementBands() {}

    public static String settlementBand(BankTransfer transfer) {
        return switch (transfer.settlementDays()) {
            case 0 -> "instant";
            case int days when days < 2 -> "next day";
            case int days when days < 5 -> "standard";
            case int _ -> "slow";
        };
    }
}
