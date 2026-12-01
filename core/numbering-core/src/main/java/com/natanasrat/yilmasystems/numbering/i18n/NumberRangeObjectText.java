package com.natanasrat.yilmasystems.numbering.i18n;

import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record NumberRangeObjectText(
        NumberRangeObjectCode objectCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public NumberRangeObjectText {
        Objects.requireNonNull(objectCode, "objectCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
