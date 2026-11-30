package com.natanasrat.yilmasystems.referencedata.geography.region;

import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;

import java.util.Objects;

/**
 * Composite identifier for a region/state/province within a country.
 */
public record RegionCode(CountryCode countryCode, String code) {
    public RegionCode {
        Objects.requireNonNull(countryCode, "countryCode cannot be null");
        Objects.requireNonNull(code, "code cannot be null");
        code = code.trim().toUpperCase();
        if (code.isEmpty() || code.length() > 6) {
            throw new IllegalArgumentException("Region code must be 1..6 chars: " + code);
        }
    }
}
