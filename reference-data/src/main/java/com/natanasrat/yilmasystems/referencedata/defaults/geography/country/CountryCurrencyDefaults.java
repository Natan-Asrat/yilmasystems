package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype.ExchangeRateTypeCode;
import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;

import java.util.Objects;

public record CountryCurrencyDefaults(
        CountryCode countryCode,
        CurrencyCode currencyCode,
        ExchangeRateTypeCode exchangeRateTypeCode
) {
    public CountryCurrencyDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(currencyCode, "currencyCode must not be null");
        Objects.requireNonNull(exchangeRateTypeCode, "exchangeRateTypeCode must not be null");
    }
}
