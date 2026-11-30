package com.natanasrat.yilmasystems.referencedata.trade.incoterm;

import com.natanasrat.yilmasystems.referencedata.trade.transportmode.TransportMode;

import java.util.Objects;

/**
 * Pure core Incoterm entity (zero cross-package dependencies).
 * Localized descriptions live in i18n.IncotermText.
 */
public final class Incoterm {

    private final IncotermCode code;
    private final IncotermTransportScope transportScope;

    public Incoterm(IncotermCode code, IncotermTransportScope transportScope) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.transportScope = Objects.requireNonNull(transportScope, "transportScope cannot be null");
    }

    public IncotermCode getCode() { return code; }
    public IncotermTransportScope getTransportScope() { return transportScope; }

    public boolean isCompatibleWith(TransportMode mode) {
        Objects.requireNonNull(mode, "mode cannot be null");
        return transportScope == IncotermTransportScope.ANY_MODE || mode.isMaritime();
    }

    @Override
    public String toString() {
        return "Incoterm[code=" + code.value() + ", scope=" + transportScope + "]";
    }
}
