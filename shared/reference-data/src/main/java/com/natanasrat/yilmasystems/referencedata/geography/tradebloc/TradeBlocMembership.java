package com.natanasrat.yilmasystems.referencedata.geography.tradebloc;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;

import java.util.Objects;

/**
 * Many-to-many membership linking a CountryCode to a TradeBlocCode
 * (e.g. ET -> AFCFTA, COMESA, IGAD; DE -> EU).
 */
public record TradeBlocMembership(
        TradeBlocCode tradeBlocCode,
        CountryCode countryCode
) {
    public TradeBlocMembership {
        Objects.requireNonNull(tradeBlocCode, "tradeBlocCode cannot be null");
        Objects.requireNonNull(countryCode, "countryCode cannot be null");
    }
}
