package com.natanasrat.yilmasystems.referencedata.i18n.financial.exchangeratetype;

import com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype.ExchangeRateTypeCode;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record ExchangeRateTypeText(
        ExchangeRateTypeCode rateTypeCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public ExchangeRateTypeText {
        Objects.requireNonNull(rateTypeCode, "rateTypeCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
