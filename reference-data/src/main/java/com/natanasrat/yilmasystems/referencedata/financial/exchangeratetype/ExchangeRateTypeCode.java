package com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype;
import java.util.Objects;

/**
 * Unique identifier for an exchange rate type
 * (e.g. "M" mid-rate, "B" bank selling, "G" bank buying, "NBE" central bank).
 */
public record ExchangeRateTypeCode(String value) {
    public ExchangeRateTypeCode {
        Objects.requireNonNull(value, "ExchangeRateTypeCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 8) {
            throw new IllegalArgumentException("ExchangeRateTypeCode must be 1..8 chars: " + value);
        }
    }
}
