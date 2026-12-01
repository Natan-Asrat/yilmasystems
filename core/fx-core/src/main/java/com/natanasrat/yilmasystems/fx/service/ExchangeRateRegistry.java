package com.natanasrat.yilmasystems.fx.service;

import com.natanasrat.yilmasystems.fx.model.ExchangeRate;
import com.natanasrat.yilmasystems.fx.port.ExchangeRatePort;
import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype.ExchangeRateTypeCode;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class ExchangeRateRegistry implements ExchangeRatePort {

    private record RateKey(
            ExchangeRateTypeCode rateTypeCode,
            CurrencyCode fromCurrency,
            CurrencyCode toCurrency
    ) {}

    private final Map<RateKey, NavigableMap<LocalDate, ExchangeRate>> rates = new ConcurrentHashMap<>();

    @Override
    public void register(ExchangeRate rate) {
        Objects.requireNonNull(rate, "rate must not be null");
        RateKey key = new RateKey(rate.rateTypeCode(), rate.fromCurrency(), rate.toCurrency());
        rates.computeIfAbsent(key, ignored -> new ConcurrentSkipListMap<>())
                .put(rate.validFrom(), rate);
    }

    @Override
    public Optional<ExchangeRate> findEffectiveRate(
            ExchangeRateTypeCode rateTypeCode,
            CurrencyCode fromCurrency,
            CurrencyCode toCurrency,
            LocalDate asOfDate
    ) {
        Objects.requireNonNull(rateTypeCode, "rateTypeCode must not be null");
        Objects.requireNonNull(fromCurrency, "fromCurrency must not be null");
        Objects.requireNonNull(toCurrency, "toCurrency must not be null");
        Objects.requireNonNull(asOfDate, "asOfDate must not be null");

        RateKey key = new RateKey(rateTypeCode, fromCurrency, toCurrency);
        NavigableMap<LocalDate, ExchangeRate> series = rates.get(key);
        if (series == null) {
            return Optional.empty();
        }
        Map.Entry<LocalDate, ExchangeRate> entry = series.floorEntry(asOfDate);
        return entry == null ? Optional.empty() : Optional.of(entry.getValue());
    }

    @Override
    public BigDecimal convert(
            BigDecimal amount,
            ExchangeRateTypeCode rateTypeCode,
            CurrencyCode fromCurrency,
            CurrencyCode toCurrency,
            LocalDate asOfDate,
            int targetScale
    ) {
        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(fromCurrency, "fromCurrency must not be null");
        Objects.requireNonNull(toCurrency, "toCurrency must not be null");
        if (fromCurrency.equals(toCurrency)) {
            return amount.setScale(targetScale, RoundingMode.HALF_UP);
        }
        ExchangeRate rate = findEffectiveRate(rateTypeCode, fromCurrency, toCurrency, asOfDate)
                .orElseThrow(() -> new IllegalStateException(
                        "No effective exchange rate found for "
                                + rateTypeCode.value() + " "
                                + fromCurrency.value() + "->" + toCurrency.value()
                                + " as of " + asOfDate
                ));
        return rate.convert(amount, targetScale);
    }
}
