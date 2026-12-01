package com.natanasrat.yilmasystems.address.model.client;

import com.natanasrat.yilmasystems.address.model.address.AddressId;
import com.natanasrat.yilmasystems.address.model.address.AddressPurpose;

import java.util.Objects;

/**
 * Links a tenant/client reference to one of its assigned Addresses with a business purpose.
 * Does NOT carry an isDefault boolean; default selection lives in defaults.ClientDefaultAddress.
 */
public record ClientAddressAssignment(
        ClientRef clientRef,
        AddressId addressId,
        AddressPurpose purpose
) {
    public ClientAddressAssignment {
        Objects.requireNonNull(clientRef, "clientRef cannot be null");
        Objects.requireNonNull(addressId, "addressId cannot be null");
        Objects.requireNonNull(purpose, "purpose cannot be null");
    }
}
