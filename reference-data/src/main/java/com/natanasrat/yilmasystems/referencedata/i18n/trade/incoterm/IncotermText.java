package com.natanasrat.yilmasystems.referencedata.i18n.trade.incoterm;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.trade.incoterm.IncotermCode;
import java.util.Objects;

public record IncotermText(
        IncotermCode incotermCode,
        LanguageCode languageCode,
        String shortText,
        String longText
) {
    public IncotermText {
        Objects.requireNonNull(incotermCode, "incotermCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (shortText == null || shortText.isBlank()) {
            throw new IllegalArgumentException("shortText must not be blank");
        }
    }
}
