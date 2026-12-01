package com.natanasrat.yilmasystems.referencedata.i18n.geography.region;

import com.natanasrat.yilmasystems.referencedata.geography.region.RegionCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record RegionText(
        RegionCode regionCode,
        LanguageCode languageCode,
        String name
) {
    public RegionText {
        Objects.requireNonNull(regionCode, "regionCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
