package com.natanasrat.yilmasystems.fx.model;

import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype.ExchangeRateTypeCode;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Objects;

public record ExchangeRate(
        ExchangeRateTypeCode rateTypeCode,
        CurrencyCode fromCurrency,
        CurrencyCode toCurrency,
        LocalDate validFrom,
        BigDecimal rate,
        int fromRatio,
        int toRatio,
        boolean indirectQuotation
) {
    public ExchangeRate {
        Objects.requireNonNull(rateTypeCode, "rateTypeCode must not be null");
        Objects.requireNonNull(fromCurrency, "fromCurrency must not be null");
        Objects.requireNonNull(toCurrency, "toCurrency must not be null");
        Objects.requireNonNull(validFrom, "validFrom must not be null");
        Objects.requireNonNull(rate, "rate must not be null");
        if (fromCurrency.equals(toCurrency)) {
            throw new IllegalArgumentException("fromCurrency and toCurrency must differ");
        }
        if (rate.signum() <= 0) {
            throw new IllegalArgumentException("rate must be positive");
        }
        if (fromRatio <= 0 || toRatio <= 0) {
            throw new IllegalArgumentException("fromRatio and toRatio must be positive");
        }
    }

    public BigDecimal convert(BigDecimal amount, int targetScale) {
        Objects.requireNonNull(amount, "amount must not be null");
        BigDecimal fromFactor = BigDecimal.valueOf(fromRatio);
        BigDecimal toFactor = BigDecimal.valueOf(toRatio);
        if (!indirectQuotation) {
            return amount.multiply(rate)
                    .multiply(toFactor)
                    .divide(fromFactor, targetScale, RoundingMode.HALF_UP);
        }
        return amount.multiply(fromFactor)
                .divide(rate.multiply(toFactor), targetScale, RoundingMode.HALF_UP);
    }
}
