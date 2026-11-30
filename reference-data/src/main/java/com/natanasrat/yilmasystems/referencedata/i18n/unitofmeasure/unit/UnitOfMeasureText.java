package com.natanasrat.yilmasystems.referencedata.i18n.unitofmeasure.unit;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit.UnitOfMeasureCode;
import java.util.Objects;

public record UnitOfMeasureText(
        UnitOfMeasureCode unitCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public UnitOfMeasureText {
        Objects.requireNonNull(unitCode, "unitCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
