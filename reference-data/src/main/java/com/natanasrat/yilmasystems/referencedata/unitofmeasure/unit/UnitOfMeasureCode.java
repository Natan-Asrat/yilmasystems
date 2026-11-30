package com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit;

import java.util.Objects;

/**
 * Unique identifier for a Unit of Measure
 * (e.g. "KG", "G", "TON", "M", "CM", "L", "EA", "BOX").
 */
public record UnitOfMeasureCode(String value) {
    public UnitOfMeasureCode {
        Objects.requireNonNull(value, "UnitOfMeasureCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 8) {
            throw new IllegalArgumentException("UnitOfMeasureCode must be 1..8 chars: " + value);
        }
    }
}
