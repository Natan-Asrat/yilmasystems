package com.natanasrat.yilmasystems.referencedata.geography.country;

import java.util.Objects;

/**
 * ISO 3166-1 alpha-2 country code (e.g. "ET", "US", "DE").
 */
public record CountryCode(String value) {
    public CountryCode {
        Objects.requireNonNull(value, "Country code cannot be null");
        value = value.trim().toUpperCase();
        if (value.length() != 2) {
            throw new IllegalArgumentException("ISO 3166-1 alpha-2 country code must be 2 chars: " + value);
        }
    }
}
