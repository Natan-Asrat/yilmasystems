package com.natanasrat.yilmasystems.referencedata.geography.tradebloc;

import java.util.Objects;

/**
 * Unique identifier for an economic/customs trade bloc or country group
 * (e.g. AFCFTA, COMESA, EAC, IGAD, EU).
 */
public record TradeBlocCode(String value) {
    public TradeBlocCode {
        Objects.requireNonNull(value, "TradeBlocCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("TradeBlocCode must be 1..16 chars: " + value);
        }
    }
}
