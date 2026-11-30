package com.natanasrat.yilmasystems.referencedata.trade.commodity;

import com.natanasrat.yilmasystems.referencedata.trade.tariffscheme.TariffSchemeCode;

import java.util.Objects;

/**
 * Composite identifier for an HS / customs commodity code within a tariff scheme
 * (e.g. ET_CUSTOMS + "09011100").
 */
public record CommodityCode(TariffSchemeCode schemeCode, String code) {
    public CommodityCode {
        Objects.requireNonNull(schemeCode, "schemeCode cannot be null");
        Objects.requireNonNull(code, "code cannot be null");
        code = code.trim().toUpperCase();
        if (code.length() < 4 || code.length() > 17) {
            throw new IllegalArgumentException("Commodity code must be 4..17 chars: " + code);
        }
    }
}
