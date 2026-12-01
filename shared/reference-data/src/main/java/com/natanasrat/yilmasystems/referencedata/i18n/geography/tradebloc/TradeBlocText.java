package com.natanasrat.yilmasystems.referencedata.i18n.geography.tradebloc;

import com.natanasrat.yilmasystems.referencedata.geography.tradebloc.TradeBlocCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record TradeBlocText(
        TradeBlocCode tradeBlocCode,
        LanguageCode languageCode,
        String shortName,
        String fullName
) {
    public TradeBlocText {
        Objects.requireNonNull(tradeBlocCode, "tradeBlocCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortName == null || shortName.isBlank()) {
            throw new IllegalArgumentException("shortName must not be blank");
        }
    }
}
