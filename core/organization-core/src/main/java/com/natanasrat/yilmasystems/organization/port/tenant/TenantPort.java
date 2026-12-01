package com.natanasrat.yilmasystems.organization.port.tenant;

import com.natanasrat.yilmasystems.organization.model.client.Client;
import com.natanasrat.yilmasystems.organization.model.client.ClientId;
import java.util.Optional;

public interface TenantPort {

    void registerClient(Client client);

    Optional<Client> findClient(ClientId clientId);
}
