package com.natanasrat.yilmasystems.referencedata.trade.incoterm;

import java.util.Objects;

/**
 * 3-character ICC Incoterm code
 * (e.g. "EXW", "FCA", "FOB", "CIF", "DAP", "DPU", "DDP").
 */
public record IncotermCode(String value) {
    public IncotermCode {
        Objects.requireNonNull(value, "IncotermCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.length() != 3) {
            throw new IllegalArgumentException("IncotermCode must be 3 chars: " + value);
        }
    }
}
