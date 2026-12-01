package com.natanasrat.yilmasystems.referencedata.geography.city;

import com.natanasrat.yilmasystems.referencedata.geography.region.RegionCode;

import java.util.Objects;

/**
 * Stable, non-null composite identifier for a city within a region.
 */
public record CityCode(RegionCode regionCode, String code) {
    public CityCode {
        Objects.requireNonNull(regionCode, "regionCode cannot be null");
        Objects.requireNonNull(code, "code cannot be null");
        code = code.trim().toUpperCase();
        if (code.isEmpty() || code.length() > 12) {
            throw new IllegalArgumentException("City code must be 1..12 chars: " + code);
        }
    }
}
