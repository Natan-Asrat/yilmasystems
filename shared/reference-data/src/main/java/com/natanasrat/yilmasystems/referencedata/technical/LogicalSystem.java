package com.natanasrat.yilmasystems.referencedata.technical;

import java.util.Objects;

/**
 * Pure core logical system entity (zero cross-package dependencies).
 */
public final class LogicalSystem {

    private final LogicalSystemId id;

    public LogicalSystem(LogicalSystemId id) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
    }

    public LogicalSystemId getId() { return id; }

    @Override
    public String toString() {
        return "LogicalSystem[id=" + id.value() + "]";
    }
}
