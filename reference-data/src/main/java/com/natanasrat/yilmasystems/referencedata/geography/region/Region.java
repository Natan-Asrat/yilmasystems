package com.natanasrat.yilmasystems.referencedata.geography.region;

import java.util.Objects;

/**
 * Pure core region/state/province entity (zero cross-package dependencies).
 * Trade/tax defaults live in defaults/ (e.g. RegionTradeDefaults)
 * and localized names live in i18n.RegionText.
 */
public final class Region {

    private final RegionCode code;

    public Region(RegionCode code) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
    }

    public RegionCode getCode() { return code; }

    @Override
    public String toString() {
        return "Region[code=" + code.countryCode().value() + "-" + code.code() + "]";
    }
}
