package com.natanasrat.yilmasystems.calendar.model.factory;

import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendarCode;

import java.time.DayOfWeek;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Core Factory / Working-Day Calendar.
 * Localized names live in i18n.FactoryCalendarText.
 */
public final class FactoryCalendar {

    private final FactoryCalendarCode code;
    private final int validFromYear;
    private final int validToYear;
    private final Set<DayOfWeek> workingDays;
    private final HolidayCalendarCode holidayCalendarCode;

    public FactoryCalendar(
            FactoryCalendarCode code,
            int validFromYear,
            int validToYear,
            Set<DayOfWeek> workingDays,
            HolidayCalendarCode holidayCalendarCode
    ) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        if (validToYear < validFromYear) {
            throw new IllegalArgumentException(
                    "validToYear " + validToYear + " cannot be before validFromYear " + validFromYear
            );
        }
        Objects.requireNonNull(workingDays, "workingDays cannot be null");
        if (workingDays.isEmpty()) {
            throw new IllegalArgumentException("workingDays cannot be empty");
        }
        this.validFromYear = validFromYear;
        this.validToYear = validToYear;
        this.workingDays = EnumSet.copyOf(workingDays);
        this.holidayCalendarCode = holidayCalendarCode;
    }

    public FactoryCalendarCode getCode() { return code; }
    public int getValidFromYear() { return validFromYear; }
    public int getValidToYear() { return validToYear; }
    public Set<DayOfWeek> getWorkingDays() { return Collections.unmodifiableSet(workingDays); }
    public Optional<HolidayCalendarCode> getHolidayCalendarCode() { return Optional.ofNullable(holidayCalendarCode); }

    public boolean coversYear(int year) {
        return year >= validFromYear && year <= validToYear;
    }

    @Override
    public String toString() {
        return "FactoryCalendar[code=" + code.value()
                + ", years=" + validFromYear + ".." + validToYear
                + ", workingDays=" + workingDays.size()
                + ", holidayCal=" + holidayCalendarCode + "]";
    }
}
