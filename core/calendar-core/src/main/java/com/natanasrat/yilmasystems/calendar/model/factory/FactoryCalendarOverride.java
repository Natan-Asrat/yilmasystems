package com.natanasrat.yilmasystems.calendar.model.factory;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Date-range override for a FactoryCalendar (e.g. company shutdowns
 * or special working Saturdays/shifts).
 */
public record FactoryCalendarOverride(
        FactoryCalendarCode factoryCalendarCode,
        LocalDate fromDate,
        LocalDate toDate,
        CalendarOverrideType type
) {
    public FactoryCalendarOverride {
        Objects.requireNonNull(factoryCalendarCode, "factoryCalendarCode cannot be null");
        Objects.requireNonNull(fromDate, "fromDate cannot be null");
        Objects.requireNonNull(toDate, "toDate cannot be null");
        Objects.requireNonNull(type, "type cannot be null");
        if (toDate.isBefore(fromDate)) {
            throw new IllegalArgumentException("toDate " + toDate + " cannot be before fromDate " + fromDate);
        }
    }

    public boolean appliesTo(LocalDate date) {
        Objects.requireNonNull(date, "date cannot be null");
        return !date.isBefore(fromDate) && !date.isAfter(toDate);
    }
}
