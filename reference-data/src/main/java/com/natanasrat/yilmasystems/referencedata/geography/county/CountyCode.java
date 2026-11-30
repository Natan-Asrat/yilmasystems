package com.natanasrat.yilmasystems.referencedata.geography.county;

import com.natanasrat.yilmasystems.referencedata.geography.region.RegionCode;

import java.util.Objects;

/**
 * Composite identifier for a county within a region.
 */
public record CountyCode(RegionCode regionCode, String code) {
    public CountyCode {
        Objects.requireNonNull(regionCode, "regionCode cannot be null");
        Objects.requireNonNull(code, "code cannot be null");
        code = code.trim().toUpperCase();
        if (code.isEmpty() || code.length() > 8) {
            throw new IllegalArgumentException("County code must be 1..8 chars: " + code);
        }
    }
}
