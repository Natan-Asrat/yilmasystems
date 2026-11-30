package com.natanasrat.yilmasystems.referencedata.technical;

import java.util.Objects;

/**
 * Unique identifier for a Logical System (e.g. "ERP_PROD_100").
 */
public record LogicalSystemId(String value) {
    public LogicalSystemId {
        Objects.requireNonNull(value, "LogicalSystemId cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 32) {
            throw new IllegalArgumentException("LogicalSystemId must be 1..32 chars: " + value);
        }
    }
}
