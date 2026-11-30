package com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension;

import java.util.Objects;

/**
 * Pure core measurement dimension (zero cross-package dependencies).
 * Base SI unit assignment lives in defaults.DimensionBaseUnit to avoid a Dimension <-> UnitOfMeasure cycle.
 * Localized names live in i18n.DimensionText.
 */
public final class Dimension {

    private final DimensionCode code;
    private final boolean standardConversionSupported;

    public Dimension(DimensionCode code, boolean standardConversionSupported) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.standardConversionSupported = standardConversionSupported;
    }

    public DimensionCode getCode() { return code; }
    public boolean isStandardConversionSupported() { return standardConversionSupported; }

    @Override
    public String toString() {
        return "Dimension[code=" + code.value() + ", convertible=" + standardConversionSupported + "]";
    }
}
