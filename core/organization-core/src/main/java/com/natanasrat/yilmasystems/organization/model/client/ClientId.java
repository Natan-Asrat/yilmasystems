package com.natanasrat.yilmasystems.organization.model.client;

import java.util.Objects;

/**
 * Unique tenant/client identifier (e.g. "100").
 */
public record ClientId(String value) {
    public ClientId {
        Objects.requireNonNull(value, "ClientId cannot be null");
        value = value.trim();
        if (value.isEmpty() || value.length() > 8) {
            throw new IllegalArgumentException("ClientId must be 1..8 chars: " + value);
        }
    }
}
