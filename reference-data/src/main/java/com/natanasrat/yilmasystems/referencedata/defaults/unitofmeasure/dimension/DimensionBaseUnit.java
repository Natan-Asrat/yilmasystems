package com.natanasrat.yilmasystems.referencedata.defaults.unitofmeasure.dimension;

import com.natanasrat.yilmasystems.referencedata.unitofmeasure.dimension.DimensionCode;
import com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit.UnitOfMeasureCode;
import java.util.Objects;

public record DimensionBaseUnit(
        DimensionCode dimensionCode,
        UnitOfMeasureCode baseUnitCode
) {
    public DimensionBaseUnit {
        Objects.requireNonNull(dimensionCode, "dimensionCode must not be null");
        Objects.requireNonNull(baseUnitCode, "baseUnitCode must not be null");
    }
}
