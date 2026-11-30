package com.natanasrat.yilmasystems.referencedata.i18n.trade.tariffscheme;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.trade.tariffscheme.TariffSchemeCode;
import java.util.Objects;

public record TariffSchemeText(
        TariffSchemeCode tariffSchemeCode,
        LanguageCode languageCode,
        String name
) {
    public TariffSchemeText {
        Objects.requireNonNull(tariffSchemeCode, "tariffSchemeCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }
}
