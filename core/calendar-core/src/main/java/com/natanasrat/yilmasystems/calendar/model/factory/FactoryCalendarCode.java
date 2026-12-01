package com.natanasrat.yilmasystems.calendar.model.factory;

import java.util.Objects;

/**
 * Unique identifier for a Factory / Working-Day Calendar
 * (e.g. "ET_STD_MON_FRI", "ET_PLANT_MON_SAT").
 */
public record FactoryCalendarCode(String value) {
    public FactoryCalendarCode {
        Objects.requireNonNull(value, "FactoryCalendarCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("FactoryCalendarCode must be 1..16 chars: " + value);
        }
    }
}
