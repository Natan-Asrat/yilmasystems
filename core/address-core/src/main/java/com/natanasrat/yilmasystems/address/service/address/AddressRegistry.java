package com.natanasrat.yilmasystems.address.service.address;

import com.natanasrat.yilmasystems.address.model.address.Address;
import com.natanasrat.yilmasystems.address.model.address.AddressId;
import com.natanasrat.yilmasystems.address.model.address.AddressVersion;
import com.natanasrat.yilmasystems.address.port.AddressPort;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class AddressRegistry implements AddressPort {

    private final Map<AddressId, Map<AddressVersion, Address>> store = new ConcurrentHashMap<>();

    @Override
    public void save(Address address) {
        Objects.requireNonNull(address, "address cannot be null");
        store.computeIfAbsent(address.getId(), ignored -> new ConcurrentHashMap<>())
                .put(address.getVersion(), address);
    }

    @Override
    public Optional<Address> findByIdAndVersion(AddressId id, AddressVersion version) {
        Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(version, "version cannot be null");
        Map<AddressVersion, Address> versions = store.get(id);
        return versions == null ? Optional.empty() : Optional.ofNullable(versions.get(version));
    }

    @Override
    public List<Address> findAllVersions(AddressId id) {
        Objects.requireNonNull(id, "id cannot be null");
        Map<AddressVersion, Address> versions = store.get(id);
        return versions == null ? List.of() : List.copyOf(new ArrayList<>(versions.values()));
    }
}
