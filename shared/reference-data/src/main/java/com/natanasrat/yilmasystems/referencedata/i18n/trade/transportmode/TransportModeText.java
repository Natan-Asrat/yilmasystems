package com.natanasrat.yilmasystems.referencedata.i18n.trade.transportmode;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.trade.transportmode.TransportModeCode;
import java.util.Objects;

public record TransportModeText(
        TransportModeCode transportModeCode,
        LanguageCode languageCode,
        String description
) {
    public TransportModeText {
        Objects.requireNonNull(transportModeCode, "transportModeCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}
