package com.natanasrat.yilmasystems.address.defaults.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryAddressDisplayDefaults(
        CountryCode countryCode,
        AddressLayoutStyle layoutStyle,
        PersonNameOrder personNameOrder,
        boolean postalCodeBeforeCity
) {
    public CountryAddressDisplayDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        Objects.requireNonNull(layoutStyle, "layoutStyle must not be null");
        Objects.requireNonNull(personNameOrder, "personNameOrder must not be null");
    }
}
