package com.natanasrat.yilmasystems.referencedata.i18n.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record CountryText(
        CountryCode countryCode,
        LanguageCode languageCode,
        String shortName,
        String fullName,
        String nationality
) {
    public CountryText {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortName == null || shortName.isBlank()) {
            throw new IllegalArgumentException("shortName must not be blank");
        }
    }
}
