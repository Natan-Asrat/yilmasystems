package com.natanasrat.yilmasystems.referencedata.geography.city;

import com.natanasrat.yilmasystems.referencedata.geography.county.CountyCode;

import java.util.Objects;
import java.util.Optional;

/**
 * Pure core city entity (zero cross-package dependencies).
 * Holds an optional CountyCode (nullable when a country/city has no county),
 * enforcing that any assigned county belongs to the same RegionCode.
 */
public final class City {

    private final CityCode code;
    private final CountyCode countyCode;

    public City(CityCode code, CountyCode countyCode) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        if (countyCode != null && !countyCode.regionCode().equals(code.regionCode())) {
            throw new IllegalArgumentException(
                    "County region " + countyCode.regionCode() + " does not match city region " + code.regionCode()
            );
        }
        this.countyCode = countyCode;
    }

    public City(CityCode code) {
        this(code, null);
    }

    public CityCode getCode() { return code; }
    public Optional<CountyCode> getCountyCode() { return Optional.ofNullable(countyCode); }

    @Override
    public String toString() {
        return "City[code=" + code.regionCode().countryCode().value()
                + "-" + code.regionCode().code() + "-" + code.code()
                + ", countyCode=" + countyCode + "]";
    }
}
