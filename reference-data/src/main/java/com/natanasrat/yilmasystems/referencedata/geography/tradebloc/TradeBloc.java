package com.natanasrat.yilmasystems.referencedata.geography.tradebloc;

import java.util.Objects;

/**
 * Pure core trade bloc / country group entity (zero cross-package dependencies).
 * Localized names live in i18n.TradeBlocText.
 */
public final class TradeBloc {

    private final TradeBlocCode code;

    public TradeBloc(TradeBlocCode code) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
    }

    public TradeBlocCode getCode() { return code; }

    @Override
    public String toString() {
        return "TradeBloc[code=" + code.value() + "]";
    }
}
