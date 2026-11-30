package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import com.natanasrat.yilmasystems.referencedata.trade.tariffscheme.TariffSchemeCode;
import java.util.Objects;

public record CountryTariffScheme(
        CountryCode countryCode,
        TariffSchemeCode tariffSchemeCode
) {
    public CountryTariffScheme {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(tariffSchemeCode, "tariffSchemeCode must not be null");
    }
}
