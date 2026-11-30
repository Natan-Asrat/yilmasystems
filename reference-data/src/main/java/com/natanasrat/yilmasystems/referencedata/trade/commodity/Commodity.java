package com.natanasrat.yilmasystems.referencedata.trade.commodity;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/**
 * Pure core HS / customs commodity entity (zero cross-package dependencies).
 * Supplementary UoM lives in defaults.CommoditySupplementaryUnit;
 * localized descriptions live in i18n.CommodityText.
 */
public final class Commodity {

    private final CommodityCode code;
    private final LocalDate validFrom;
    private final LocalDate validTo;

    public Commodity(CommodityCode code, LocalDate validFrom, LocalDate validTo) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.validFrom = Objects.requireNonNull(validFrom, "validFrom cannot be null");
        if (validTo != null && validTo.isBefore(validFrom)) {
            throw new IllegalArgumentException("validTo " + validTo + " cannot be before validFrom " + validFrom);
        }
        this.validTo = validTo;
    }

    public Commodity(CommodityCode code, LocalDate validFrom) {
        this(code, validFrom, null);
    }

    public CommodityCode getCode() { return code; }
    public LocalDate getValidFrom() { return validFrom; }
    public Optional<LocalDate> getValidTo() { return Optional.ofNullable(validTo); }

    public boolean isActiveOn(LocalDate date) {
        Objects.requireNonNull(date, "date cannot be null");
        return !date.isBefore(validFrom) && (validTo == null || !date.isAfter(validTo));
    }

    @Override
    public String toString() {
        return "Commodity[code=" + code.schemeCode().value() + ":" + code.code()
                + ", validFrom=" + validFrom + ", validTo=" + validTo + "]";
    }
}
