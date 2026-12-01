package com.natanasrat.yilmasystems.calendar.model.holiday;

import java.util.Objects;

/**
 * Unique identifier for a Public Holiday definition
 * (e.g. "ET_ADWA", "ET_ENKUTATASH", "ET_FASIKA", "ET_EID_FITR").
 */
public record PublicHolidayCode(String value) {
    public PublicHolidayCode {
        Objects.requireNonNull(value, "PublicHolidayCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 24) {
            throw new IllegalArgumentException("PublicHolidayCode must be 1..24 chars: " + value);
        }
    }
}
