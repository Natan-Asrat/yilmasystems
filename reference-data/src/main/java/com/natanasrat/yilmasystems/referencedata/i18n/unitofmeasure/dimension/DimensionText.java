package com.natanasrat.yilmasystems.referencedata.i18n.unitofmeasure.dimension;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension.DimensionCode;
import java.util.Objects;

public record DimensionText(
        DimensionCode dimensionCode,
        LanguageCode languageCode,
        String name
) {
    public DimensionText {
        Objects.requireNonNull(dimensionCode, "dimensionCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
