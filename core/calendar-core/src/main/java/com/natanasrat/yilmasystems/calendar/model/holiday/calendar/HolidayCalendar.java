package com.natanasrat.yilmasystems.calendar.model.holiday.calendar;

import com.natanasrat.yilmasystems.calendar.model.holiday.PublicHolidayCode;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/**
 * Core Public Holiday Calendar grouping PublicHolidayCodes for a year range.
 * Country assignment lives in defaults.CountryHolidayCalendar;
 * localized names live in i18n.HolidayCalendarText.
 */
public final class HolidayCalendar {

    private final HolidayCalendarCode code;
    private final int validFromYear;
    private final int validToYear;
    private final Set<PublicHolidayCode> holidayCodes;

    public HolidayCalendar(
            HolidayCalendarCode code,
            int validFromYear,
            int validToYear,
            Set<PublicHolidayCode> holidayCodes
    ) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        if (validToYear < validFromYear) {
            throw new IllegalArgumentException(
                    "validToYear " + validToYear + " cannot be before validFromYear " + validFromYear
            );
        }
        Objects.requireNonNull(holidayCodes, "holidayCodes cannot be null");
        this.validFromYear = validFromYear;
        this.validToYear = validToYear;
        this.holidayCodes = Set.copyOf(holidayCodes);
    }

    public HolidayCalendarCode getCode() { return code; }
    public int getValidFromYear() { return validFromYear; }
    public int getValidToYear() { return validToYear; }
    public Set<PublicHolidayCode> getHolidayCodes() { return Collections.unmodifiableSet(holidayCodes); }

    public boolean coversYear(int year) {
        return year >= validFromYear && year <= validToYear;
    }

    @Override
    public String toString() {
        return "HolidayCalendar[code=" + code.value()
                + ", years=" + validFromYear + ".." + validToYear
                + ", holidays=" + holidayCodes.size() + "]";
    }
}
