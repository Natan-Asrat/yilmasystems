package com.natanasrat.yilmasystems.referencedata.defaults.geography.region;

import com.natanasrat.yilmasystems.referencedata.geography.region.RegionCode;
import java.util.Objects;

public record RegionTradeDefaults(
        RegionCode regionCode,
        String statisticalRegionCode
) {
    public RegionTradeDefaults {
        Objects.requireNonNull(regionCode, "regionCode must not be null");
        if (statisticalRegionCode == null || statisticalRegionCode.isBlank()) {
            throw new IllegalArgumentException("statisticalRegionCode must not be blank");
        }
    }
}
