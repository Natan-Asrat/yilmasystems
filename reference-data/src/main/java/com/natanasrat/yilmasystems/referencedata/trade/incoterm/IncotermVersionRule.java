package com.natanasrat.yilmasystems.referencedata.trade.incoterm;

import java.util.Objects;

/**
 * Defines which Incoterms are valid under a given ICC version and whether
 * a named port/place is mandatory.
 */
public record IncotermVersionRule(
        IncotermVersionCode versionCode,
        IncotermCode incotermCode,
        boolean locationMandatory
) {
    public IncotermVersionRule {
        Objects.requireNonNull(versionCode, "versionCode cannot be null");
        Objects.requireNonNull(incotermCode, "incotermCode cannot be null");
    }
}
