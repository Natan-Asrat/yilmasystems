package com.natanasrat.yilmasystems.referencedata.i18n.trade.commodity;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import com.natanasrat.yilmasystems.referencedata.trade.commodity.CommodityCode;
import java.util.Objects;

public record CommodityText(
        CommodityCode commodityCode,
        LanguageCode languageCode,
        String description
) {
    public CommodityText {
        Objects.requireNonNull(commodityCode, "commodityCode must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}
