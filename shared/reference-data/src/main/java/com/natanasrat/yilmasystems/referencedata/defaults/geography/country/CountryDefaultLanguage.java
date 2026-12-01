package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record CountryDefaultLanguage(
        CountryCode countryCode,
        LanguageCode languageCode
) {
    public CountryDefaultLanguage {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
    }
}
