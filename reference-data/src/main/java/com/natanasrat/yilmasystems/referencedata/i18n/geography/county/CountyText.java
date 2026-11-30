package com.natanasrat.yilmasystems.referencedata.i18n.geography.county;

import com.natanasrat.yilmasystems.referencedata.geography.county.CountyCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record CountyText(
        CountyCode countyCode,
        LanguageCode languageCode,
        String name
) {
    public CountyText {
        Objects.requireNonNull(countyCode, "countyCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
