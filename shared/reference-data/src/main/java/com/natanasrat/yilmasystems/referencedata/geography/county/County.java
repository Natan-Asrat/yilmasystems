package com.natanasrat.yilmasystems.referencedata.geography.county;

import java.util.Objects;

/**
 * Pure core county entity (zero cross-package dependencies).
 * Localized names live in i18n.CountyText.
 */
public final class County {

    private final CountyCode code;

    public County(CountyCode code) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
    }

    public CountyCode getCode() { return code; }

    @Override
    public String toString() {
        return "County[code=" + code.regionCode().countryCode().value()
                + "-" + code.regionCode().code() + "-" + code.code() + "]";
    }
}
