package com.natanasrat.yilmasystems.calendar.i18n;

import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendarCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record FactoryCalendarText(
        FactoryCalendarCode factoryCalendarCode,
        LanguageCode languageCode,
        String description
) {
    public FactoryCalendarText {
        Objects.requireNonNull(factoryCalendarCode, "factoryCalendarCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}
