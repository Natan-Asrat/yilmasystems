package com.natanasrat.yilmasystems.calendar.model.holiday;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Explicit year-to-date mapping for movable/lunar/non-Gregorian public holidays
 * (e.g. Ethiopian Easter / Fasika, Eid al-Fitr, Eid al-Adha, Enkutatash leap shifts).
 */
public record FloatingHolidayDate(
        PublicHolidayCode holidayCode,
        int year,
        LocalDate date
) {
    public FloatingHolidayDate {
        Objects.requireNonNull(holidayCode, "holidayCode cannot be null");
        Objects.requireNonNull(date, "date cannot be null");
        if (date.getYear() != year) {
            throw new IllegalArgumentException(
                    "FloatingHolidayDate year " + year + " does not match date " + date
            );
        }
    }
}
