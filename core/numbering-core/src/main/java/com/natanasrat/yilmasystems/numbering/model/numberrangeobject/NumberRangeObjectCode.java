package com.natanasrat.yilmasystems.numbering.model.numberrangeobject;

public record NumberRangeObjectCode(String value) {
    public NumberRangeObjectCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("NumberRangeObjectCode must not be blank");
        }
        value = value.trim().toUpperCase();
        if (value.length() > 16) {
            throw new IllegalArgumentException("NumberRangeObjectCode must be at most 16 characters");
        }
    }
}
