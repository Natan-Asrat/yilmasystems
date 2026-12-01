package com.natanasrat.yilmasystems.address.service.client;

import com.natanasrat.yilmasystems.address.model.address.AddressId;
import com.natanasrat.yilmasystems.address.model.address.AddressPurpose;
import com.natanasrat.yilmasystems.address.model.client.ClientAddressAssignment;
import com.natanasrat.yilmasystems.address.model.client.ClientRef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * In-memory registry of Client-to-Address assignments keyed by opaque ClientRef.
 */
public final class ClientAddressRegistry {

    private final Map<ClientRef, List<ClientAddressAssignment>> byClient = new HashMap<>();

    public void assign(ClientRef clientRef, AddressId addressId, AddressPurpose purpose) {
        ClientAddressAssignment assignment = new ClientAddressAssignment(clientRef, addressId, purpose);
        byClient.computeIfAbsent(clientRef, k -> new ArrayList<>()).add(assignment);
    }

    public List<ClientAddressAssignment> findByClient(ClientRef clientRef) {
        Objects.requireNonNull(clientRef, "clientRef cannot be null");
        return Collections.unmodifiableList(byClient.getOrDefault(clientRef, List.of()));
    }

    public boolean hasAssignment(ClientRef clientRef, AddressId addressId) {
        Objects.requireNonNull(clientRef, "clientRef cannot be null");
        Objects.requireNonNull(addressId, "addressId cannot be null");
        return findByClient(clientRef).stream().anyMatch(a -> a.addressId().equals(addressId));
    }
}
