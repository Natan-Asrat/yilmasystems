package com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit;

import com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension.DimensionCode;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;

/**
 * Pure core Unit of Measure definition (zero cross-package dependencies).
 * Conversion to the dimension's base SI unit follows:
 * baseValue = (value * numerator / denominator) * 10^exponent10 + additiveOffset
 * Localized symbols and names live in i18n.UnitOfMeasureText.
 */
public final class UnitOfMeasure {

    private final UnitOfMeasureCode code;
    private final DimensionCode dimensionCode;
    private final String isoCode;
    private final int displayDecimalPlaces;
    private final long numerator;
    private final long denominator;
    private final int exponent10;
    private final BigDecimal additiveOffset;

    public UnitOfMeasure(
            UnitOfMeasureCode code,
            DimensionCode dimensionCode,
            String isoCode,
            int displayDecimalPlaces,
            long numerator,
            long denominator,
            int exponent10,
            BigDecimal additiveOffset
    ) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.dimensionCode = Objects.requireNonNull(dimensionCode, "dimensionCode cannot be null");
        if (displayDecimalPlaces < 0 || displayDecimalPlaces > 6) {
            throw new IllegalArgumentException("displayDecimalPlaces must be 0..6: " + displayDecimalPlaces);
        }
        if (numerator <= 0) {
            throw new IllegalArgumentException("numerator must be positive: " + numerator);
        }
        if (denominator <= 0) {
            throw new IllegalArgumentException("denominator must be positive: " + denominator);
        }
        this.isoCode = isoCode == null ? null : isoCode.trim().toUpperCase();
        this.displayDecimalPlaces = displayDecimalPlaces;
        this.numerator = numerator;
        this.denominator = denominator;
        this.exponent10 = exponent10;
        this.additiveOffset = additiveOffset == null ? BigDecimal.ZERO : additiveOffset;
    }

    public UnitOfMeasure(
            UnitOfMeasureCode code,
            DimensionCode dimensionCode,
            String isoCode,
            int displayDecimalPlaces
    ) {
        this(code, dimensionCode, isoCode, displayDecimalPlaces, 1L, 1L, 0, BigDecimal.ZERO);
    }

    public UnitOfMeasureCode getCode() { return code; }
    public DimensionCode getDimensionCode() { return dimensionCode; }
    public Optional<String> getIsoCode() { return Optional.ofNullable(isoCode); }
    public int getDisplayDecimalPlaces() { return displayDecimalPlaces; }
    public long getNumerator() { return numerator; }
    public long getDenominator() { return denominator; }
    public int getExponent10() { return exponent10; }
    public BigDecimal getAdditiveOffset() { return additiveOffset; }

    @Override
    public String toString() {
        return "UnitOfMeasure[code=" + code.value()
                + ", dim=" + dimensionCode.value()
                + ", iso=" + isoCode + "]";
    }
}
