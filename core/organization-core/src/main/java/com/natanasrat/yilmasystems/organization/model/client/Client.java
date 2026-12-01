package com.natanasrat.yilmasystems.organization.model.client;

import com.natanasrat.yilmasystems.referencedata.technical.LogicalSystemId;
import java.util.Objects;
import java.util.Optional;

/**
 * Top-level organizational tenant.
 * References technical.LogicalSystemId from reference-data.
 * Default currency lives in defaults.ClientDefaultCurrency;
 * address assignments live in address-core via ClientRef.
 */
public final class Client {

    private final ClientId id;
    private final String name;
    private final LogicalSystemId logicalSystemId;

    public Client(ClientId id, String name, LogicalSystemId logicalSystemId) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Client name cannot be blank");
        }
        this.name = trimmed;
        this.logicalSystemId = logicalSystemId;
    }

    public Client(ClientId id, String name) {
        this(id, name, null);
    }

    public ClientId getId() { return id; }
    public String getName() { return name; }
    public Optional<LogicalSystemId> getLogicalSystemId() { return Optional.ofNullable(logicalSystemId); }

    @Override
    public String toString() {
        return "Client[id=" + id.value() + ", name=" + name + ", logicalSystemId=" + logicalSystemId + "]";
    }
}
