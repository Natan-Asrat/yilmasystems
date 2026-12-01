package com.natanasrat.yilmasystems.referencedata.i18n.language;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record LanguageText(
        LanguageCode targetLanguageCode,
        LanguageCode displayLanguageCode,
        String name
) {
    public LanguageText {
        Objects.requireNonNull(targetLanguageCode, "targetLanguageCode must not be null");
        Objects.requireNonNull(displayLanguageCode, "displayLanguageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
