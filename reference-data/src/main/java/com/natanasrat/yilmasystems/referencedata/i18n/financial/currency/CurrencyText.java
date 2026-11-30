package com.natanasrat.yilmasystems.referencedata.i18n.financial.currency;

import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record CurrencyText(
        CurrencyCode currencyCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public CurrencyText {
        Objects.requireNonNull(currencyCode, "currencyCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
