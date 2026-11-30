package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryFormatDefaults(
        CountryCode countryCode,
        String dateFormatPattern,
        char decimalSeparator,
        char thousandsSeparator
) {
    public CountryFormatDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        if (dateFormatPattern == null || dateFormatPattern.isBlank()) {
            throw new IllegalArgumentException("dateFormatPattern must not be blank");
        }
        if (decimalSeparator == thousandsSeparator) {
            throw new IllegalArgumentException("decimalSeparator and thousandsSeparator must differ");
        }
    }
}
