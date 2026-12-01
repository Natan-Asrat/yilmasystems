package com.natanasrat.yilmasystems.address.model.address;

import java.util.Objects;
import java.util.UUID;

/**
 * Unique identifier for an Address record.
 */
public record AddressId(UUID value) {
    public AddressId {
        Objects.requireNonNull(value, "AddressId value cannot be null");
    }

    public static AddressId newId() {
        return new AddressId(UUID.randomUUID());
    }
}
