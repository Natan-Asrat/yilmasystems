package com.natanasrat.yilmasystems.address.model.address;

import java.util.Objects;

/**
 * Address representation version (e.g. International Latin vs. local script).
 * Localized descriptions live in i18n.AddressVersionText.
 */
public record AddressVersion(String value) {
    public static final AddressVersion INTERNATIONAL = new AddressVersion("INT");

    public AddressVersion {
        Objects.requireNonNull(value, "AddressVersion cannot be null");
        value = value.trim().toUpperCase();
        if (value.isEmpty() || value.length() > 8) {
            throw new IllegalArgumentException("AddressVersion must be 1..8 chars: " + value);
        }
    }
}
