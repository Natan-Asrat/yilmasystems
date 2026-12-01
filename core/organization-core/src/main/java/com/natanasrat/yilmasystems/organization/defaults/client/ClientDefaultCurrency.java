package com.natanasrat.yilmasystems.organization.defaults.client;

import com.natanasrat.yilmasystems.organization.model.client.ClientId;
import com.natanasrat.yilmasystems.referencedata.financial.currency.CurrencyCode;
import java.util.Objects;

public record ClientDefaultCurrency(
        ClientId clientId,
        CurrencyCode currencyCode
) {
    public ClientDefaultCurrency {
        Objects.requireNonNull(clientId, "clientId must not be null");
        Objects.requireNonNull(currencyCode, "currencyCode must not be null");
    }
}
