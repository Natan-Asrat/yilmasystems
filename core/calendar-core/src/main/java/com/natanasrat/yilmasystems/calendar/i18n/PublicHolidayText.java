package com.natanasrat.yilmasystems.calendar.i18n;

import com.natanasrat.yilmasystems.calendar.model.holiday.PublicHolidayCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record PublicHolidayText(
        PublicHolidayCode holidayCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public PublicHolidayText {
        Objects.requireNonNull(holidayCode, "holidayCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
