package com.natanasrat.yilmasystems.organization.service.tenant;

import com.natanasrat.yilmasystems.organization.model.client.Client;
import com.natanasrat.yilmasystems.organization.model.client.ClientId;
import com.natanasrat.yilmasystems.organization.port.tenant.TenantPort;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class TenantRegistry implements TenantPort {

    private final Map<ClientId, Client> clients = new ConcurrentHashMap<>();

    @Override
    public void registerClient(Client client) {
        Objects.requireNonNull(client, "client cannot be null");
        clients.put(client.getId(), client);
    }

    @Override
    public Optional<Client> findClient(ClientId clientId) {
        Objects.requireNonNull(clientId, "clientId cannot be null");
        return Optional.ofNullable(clients.get(clientId));
    }
}
