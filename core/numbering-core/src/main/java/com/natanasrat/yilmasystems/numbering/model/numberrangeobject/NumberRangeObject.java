package com.natanasrat.yilmasystems.numbering.model.numberrangeobject;

import java.util.Objects;

public record NumberRangeObject(
        NumberRangeObjectCode code,
        int numberLength,
        boolean fiscalYearDependent,
        boolean scopeRequired
) {
    public NumberRangeObject {
        Objects.requireNonNull(code, "code must not be null");
        if (numberLength < 1 || numberLength > 18) {
            throw new IllegalArgumentException("numberLength must be between 1 and 18");
        }
    }
}
