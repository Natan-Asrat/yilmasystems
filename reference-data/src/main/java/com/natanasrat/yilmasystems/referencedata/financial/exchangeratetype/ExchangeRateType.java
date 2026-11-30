package com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype;

import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;

import java.util.Objects;
import java.util.Optional;

/**
 * Pure static exchange rate type master data (zero cross-package dependencies).
 * Daily time-series ExchangeRate records live in fx-service.
 * Localized names live in i18n.ExchangeRateTypeText.
 */
public final class ExchangeRateType {

    private final ExchangeRateTypeCode code;
    private final CurrencyCode referenceCurrencyCode;
    private final boolean invertedAllowed;

    public ExchangeRateType(
            ExchangeRateTypeCode code,
            CurrencyCode referenceCurrencyCode,
            boolean invertedAllowed
    ) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.referenceCurrencyCode = referenceCurrencyCode;
        this.invertedAllowed = invertedAllowed;
    }

    public ExchangeRateType(ExchangeRateTypeCode code) {
        this(code, null, false);
    }

    public ExchangeRateTypeCode getCode() { return code; }
    public Optional<CurrencyCode> getReferenceCurrencyCode() { return Optional.ofNullable(referenceCurrencyCode); }
    public boolean isInvertedAllowed() { return invertedAllowed; }

    @Override
    public String toString() {
        return "ExchangeRateType[code=" + code.value() + ", refCurrency=" + referenceCurrencyCode + "]";
    }
}
