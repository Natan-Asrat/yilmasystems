package com.natanasrat.yilmasystems.calendar.model.holiday.calendar;

import java.util.Objects;

/**
 * Unique identifier for a Public Holiday Calendar
 * (e.g. "ET_NATIONAL", "US_FEDERAL").
 */
public record HolidayCalendarCode(String value) {
    public HolidayCalendarCode {
        Objects.requireNonNull(value, "HolidayCalendarCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("HolidayCalendarCode must be 1..16 chars: " + value);
        }
    }
}
