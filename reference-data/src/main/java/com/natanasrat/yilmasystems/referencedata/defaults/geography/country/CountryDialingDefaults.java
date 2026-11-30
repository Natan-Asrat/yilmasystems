package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryDialingDefaults(
        CountryCode countryCode,
        String internationalCallingCode,
        String internationalAccessPrefix,
        String nationalTrunkPrefix
) {
    public CountryDialingDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        if (internationalCallingCode == null || internationalCallingCode.isBlank()) {
            throw new IllegalArgumentException("internationalCallingCode must not be blank");
        }
    }
}
