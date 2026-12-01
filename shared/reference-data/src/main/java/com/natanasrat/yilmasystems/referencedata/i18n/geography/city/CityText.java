package com.natanasrat.yilmasystems.referencedata.i18n.geography.city;

import com.natanasrat.yilmasystems.referencedata.geography.city.CityCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record CityText(
        CityCode cityCode,
        LanguageCode languageCode,
        String name
) {
    public CityText {
        Objects.requireNonNull(cityCode, "cityCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
