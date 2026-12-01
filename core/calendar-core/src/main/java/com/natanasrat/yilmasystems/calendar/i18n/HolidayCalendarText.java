package com.natanasrat.yilmasystems.calendar.i18n;

import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendarCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record HolidayCalendarText(
        HolidayCalendarCode holidayCalendarCode,
        LanguageCode languageCode,
        String description
) {
    public HolidayCalendarText {
        Objects.requireNonNull(holidayCalendarCode, "holidayCalendarCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}
