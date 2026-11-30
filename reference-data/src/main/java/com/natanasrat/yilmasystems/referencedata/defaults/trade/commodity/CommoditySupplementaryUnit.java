package com.natanasrat.yilmasystems.referencedata.defaults.trade.commodity;

import com.natanasrat.yilmasystems.referencedata.trade.commodity.CommodityCode;
import com.natanasrat.yilmasystems.referencedata.unitofmeasure.unit.UnitOfMeasureCode;
import java.util.Objects;

public record CommoditySupplementaryUnit(
        CommodityCode commodityCode,
        UnitOfMeasureCode supplementaryUnitCode
) {
    public CommoditySupplementaryUnit {
        Objects.requireNonNull(commodityCode, "commodityCode must not be null");
        Objects.requireNonNull(supplementaryUnitCode, "supplementaryUnitCode must not be null");
    }
}
