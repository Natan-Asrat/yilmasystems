package com.natanasrat.yilmasystems.address.model.client;

import java.util.Objects;

/**
 * Lightweight opaque foreign reference to a tenant/client owned by organization-core.
 * Keeps address-core completely decoupled from organization-core.
 */
public record ClientRef(String value) {
    public ClientRef {
        Objects.requireNonNull(value, "ClientRef value cannot be null");
    }
}
