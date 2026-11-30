package com.natanasrat.yilmasystems.referencedata.language;

import java.util.Objects;

/**
 * Unique BCP-47 language tag (e.g. "en", "en-GB", "am-ET").
 */
public record LanguageCode(String value) {
    public LanguageCode {
        Objects.requireNonNull(value, "Language code cannot be null");
        value = value.trim();
        if (value.isEmpty() || value.length() > 16) {
            throw new IllegalArgumentException("Language code must be 1..16 chars (BCP-47): " + value);
        }
    }
}
