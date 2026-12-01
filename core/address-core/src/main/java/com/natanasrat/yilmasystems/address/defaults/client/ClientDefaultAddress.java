package com.natanasrat.yilmasystems.address.defaults.client;

import com.natanasrat.yilmasystems.address.model.address.AddressId;
import com.natanasrat.yilmasystems.address.model.client.ClientRef;
import java.util.Objects;

public record ClientDefaultAddress(
        ClientRef clientRef,
        AddressId addressId
) {
    public ClientDefaultAddress {
        Objects.requireNonNull(clientRef, "clientRef must not be null");
        Objects.requireNonNull(addressId, "addressId must not be null");
    }
}