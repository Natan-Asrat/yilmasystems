package com.natanasrat.yilmasystems.referencedata.trade.incoterm;

import java.util.Objects;

/**
 * ICC Incoterms revision identifier (e.g. "2010", "2020").
 */
public record IncotermVersionCode(String value) {
    public IncotermVersionCode {
        Objects.requireNonNull(value, "IncotermVersionCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 8) {
            throw new IllegalArgumentException("IncotermVersionCode must be 1..8 chars: " + value);
        }
    }
}
