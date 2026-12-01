package com.natanasrat.yilmasystems.calendar.defaults.country;

import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendarCode;
import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryHolidayCalendar(
        CountryCode countryCode,
        HolidayCalendarCode holidayCalendarCode
) {
    public CountryHolidayCalendar {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(holidayCalendarCode, "holidayCalendarCode must not be null");
    }
}
