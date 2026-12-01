package com.natanasrat.yilmasystems.fx.port;

import com.natanasrat.yilmasystems.fx.model.ExchangeRate;
import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import com.natanasrat.yilmasystems.referencedata.financial.exchangeratetype.ExchangeRateTypeCode;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public interface ExchangeRatePort {

    void register(ExchangeRate rate);

    Optional<ExchangeRate> findEffectiveRate(
            ExchangeRateTypeCode rateTypeCode,
            CurrencyCode fromCurrency,
            CurrencyCode toCurrency,
            LocalDate asOfDate
    );

    BigDecimal convert(
            BigDecimal amount,
            ExchangeRateTypeCode rateTypeCode,
            CurrencyCode fromCurrency,
            CurrencyCode toCurrency,
            LocalDate asOfDate,
            int targetScale
    );
}
