package com.natanasrat.yilmasystems.referencedata.financial.currency;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/**
 * Pure core currency definition (zero cross-package dependencies).
 */
public final class Currency {

    private final CurrencyCode code;
    private final int decimalPlaces;
    private final LocalDate validUntil;

    public Currency(CurrencyCode code, int decimalPlaces, LocalDate validUntil) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        if (decimalPlaces < 0 || decimalPlaces > 6) {
            throw new IllegalArgumentException("decimalPlaces must be between 0 and 6: " + decimalPlaces);
        }
        this.decimalPlaces = decimalPlaces;
        this.validUntil = validUntil;
    }

    public Currency(CurrencyCode code, int decimalPlaces) {
        this(code, decimalPlaces, null);
    }

    public CurrencyCode getCode() { return code; }
    public int getDecimalPlaces() { return decimalPlaces; }
    public Optional<LocalDate> getValidUntil() { return Optional.ofNullable(validUntil); }

    @Override
    public String toString() {
        return "Currency[code=" + code.value() + ", decimals=" + decimalPlaces + "]";
    }
}
