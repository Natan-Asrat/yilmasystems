package com.natanasrat.yilmasystems.address.port;

import com.natanasrat.yilmasystems.address.model.address.Address;
import com.natanasrat.yilmasystems.address.model.address.AddressId;
import com.natanasrat.yilmasystems.address.model.address.AddressVersion;
import java.util.List;
import java.util.Optional;

public interface AddressPort {

    void save(Address address);

    Optional<Address> findByIdAndVersion(AddressId id, AddressVersion version);

    List<Address> findAllVersions(AddressId id);
}
