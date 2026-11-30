package com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit;

import com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension.Dimension;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Objects;

/**
 * Stateless exact BigDecimal converter between Units of Measure in the same convertible Dimension.
 */
public final class UnitConverter {

    private static final MathContext MC = MathContext.DECIMAL128;

    private UnitConverter() {}

    public static BigDecimal convert(
            BigDecimal quantity,
            UnitOfMeasure from,
            UnitOfMeasure to,
            Dimension dimension
    ) {
        Objects.requireNonNull(quantity, "quantity cannot be null");
        Objects.requireNonNull(from, "from cannot be null");
        Objects.requireNonNull(to, "to cannot be null");
        Objects.requireNonNull(dimension, "dimension cannot be null");

        if (!dimension.isStandardConversionSupported()) {
            throw new IllegalArgumentException(
                    "Dimension " + dimension.getCode().value() + " does not support global standard conversions"
            );
        }
        if (!from.getDimensionCode().equals(dimension.getCode())
                || !to.getDimensionCode().equals(dimension.getCode())) {
            throw new IllegalArgumentException(
                    "Cannot convert across dimensions: " + from.getDimensionCode().value()
                            + " -> " + to.getDimensionCode().value()
            );
        }
        if (from.getCode().equals(to.getCode())) {
            return quantity;
        }

        BigDecimal baseValue = quantity
                .multiply(BigDecimal.valueOf(from.getNumerator()), MC)
                .divide(BigDecimal.valueOf(from.getDenominator()), MC)
                .scaleByPowerOfTen(from.getExponent10())
                .add(from.getAdditiveOffset(), MC);

        BigDecimal result = baseValue
                .subtract(to.getAdditiveOffset(), MC)
                .scaleByPowerOfTen(-to.getExponent10())
                .multiply(BigDecimal.valueOf(to.getDenominator()), MC)
                .divide(BigDecimal.valueOf(to.getNumerator()), MC);

        return result.stripTrailingZeros();
    }
}
