package com.natanasrat.yilmasystems.referencedata.defaults.geography.country;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import java.util.Objects;

public record CountryVehicleDefaults(
        CountryCode countryCode,
        String vehicleRegistrationCode
) {
    public CountryVehicleDefaults {
        Objects.requireNonNull(countryCode, "countryCode must not be null");
        if (vehicleRegistrationCode == null || vehicleRegistrationCode.isBlank()) {
            throw new IllegalArgumentException("vehicleRegistrationCode must not be blank");
        }
    }
}
