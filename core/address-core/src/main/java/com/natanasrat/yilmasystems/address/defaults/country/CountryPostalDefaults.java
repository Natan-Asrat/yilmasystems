package com.natanasrat.yilmasystems.address.defaults.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryPostalDefaults(
        CountryCode countryCode,
        PostalCodeRule postalCodeRule,
        Integer minLength,
        Integer maxLength,
        String regexPattern
) {
    public CountryPostalDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(postalCodeRule, "postalCodeRule must not be null");
        if (minLength != null && minLength < 0) {
            throw new IllegalArgumentException("minLength must not be negative");
        }
        if (maxLength != null && minLength != null && maxLength < minLength) {
            throw new IllegalArgumentException("maxLength must be >= minLength");
        }
    }
}
