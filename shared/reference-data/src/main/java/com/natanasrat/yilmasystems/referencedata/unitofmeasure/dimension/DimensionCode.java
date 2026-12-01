package com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension;

import java.util.Objects;

/**
 * Unique identifier for a physical measurement dimension
 * (e.g. "MASS", "LENGTH", "VOLUME", "TIME", "TEMPERATURE", "COUNT").
 */
public record DimensionCode(String value) {
    public DimensionCode {
        Objects.requireNonNull(value, "DimensionCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("DimensionCode must be 1..16 chars: " + value);
        }
    }
}
