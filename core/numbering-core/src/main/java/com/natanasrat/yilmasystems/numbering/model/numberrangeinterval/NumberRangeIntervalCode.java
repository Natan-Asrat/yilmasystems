package com.natanasrat.yilmasystems.numbering.model.numberrangeinterval;

public record NumberRangeIntervalCode(String value) {
    public NumberRangeIntervalCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("NumberRangeIntervalCode must not be blank");
        }
        value = value.trim().toUpperCase();
        if (value.length() > 4) {
            throw new IllegalArgumentException("NumberRangeIntervalCode must be at most 4 characters");
        }
    }
}
