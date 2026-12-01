package com.natanasrat.yilmasystems.referencedata.trade.tariffscheme;

import java.util.Objects;

/**
 * Unique identifier for a customs tariff numbering scheme
 * (e.g. "HS_GLOBAL", "ET_CUSTOMS", "EU_CN", "US_HTS").
 * Decouples trade.CommodityCode from geography.CountryCode;
 * country mapping lives in defaults.CountryTariffScheme.
 */
public record TariffSchemeCode(String value) {
    public TariffSchemeCode {
        Objects.requireNonNull(value, "TariffSchemeCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("TariffSchemeCode must be 1..16 chars: " + value);
        }
    }
}
