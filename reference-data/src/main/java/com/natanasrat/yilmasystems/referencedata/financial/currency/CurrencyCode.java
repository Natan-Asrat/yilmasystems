package com.natanasrat.yilmasystems.referencedata.financial.currency;

import java.util.Objects;

/**
 * ISO 4217 3-character currency code (e.g. "ETB", "USD", "JPY").
 */
public record CurrencyCode(String value) {
    public CurrencyCode {
        Objects.requireNonNull(value, "Currency code cannot be null");
        value = value.trim().toUpperCase();
        if (value.length() != 3) {
            throw new IllegalArgumentException("ISO 4217 currency code must be 3 chars: " + value);
        }
    }
}
