package com.natanasrat.yilmasystems.referencedata.i18n.language;

import com.natanasrat.yilmasystems.referencedata.language.LanguageCode;
import java.util.Objects;

public record Language(
        LanguageCode code,
        String iso639Alpha3,
        WritingDirection writingDirection
) {
    public Language {
        Objects.requireNonNull(code, "code must not be null");
        Objects.requireNonNull(writingDirection, "writingDirection must not be null");
        if (iso639Alpha3 == null || iso639Alpha3.isBlank() || iso639Alpha3.trim().length() != 3) {
            throw new IllegalArgumentException("iso639Alpha3 must be a 3-letter ISO 639-2/3 code");
        }
        iso639Alpha3 = iso639Alpha3.trim().toLowerCase();
    }
}
