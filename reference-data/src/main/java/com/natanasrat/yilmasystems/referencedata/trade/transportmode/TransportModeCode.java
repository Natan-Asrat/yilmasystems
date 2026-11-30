package com.natanasrat.yilmasystems.referencedata.trade.transportmode;

import java.util.Objects;

/**
 * Global UN/CEFACT mode of transport code
 * (e.g. "SEA", "ROAD", "RAIL", "AIR", "MAIL", "MULTIMODAL", "INLAND_WATERWAY", "PIPELINE").
 */
public record TransportModeCode(String value) {
    public TransportModeCode {
        Objects.requireNonNull(value, "TransportModeCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 24) {
            throw new IllegalArgumentException("TransportModeCode must be 1..24 chars: " + value);
        }
    }
}
