package com.natanasrat.yilmasystems.address.i18n.address;

import com.natanasrat.yilmasystems.address.model.address.AddressVersion;
import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record AddressVersionText(
        AddressVersion addressVersion,
        LanguageCode languageCode,
        String description
) {
    public AddressVersionText {
        Objects.requireNonNull(addressVersion, "addressVersion must not be null");
        Objects.requireNonNull(languageCode, "languageCode must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}

