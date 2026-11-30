package com.natanasrat.yilmasystems.referencedata.trade.transportmode;

import java.util.Objects;

/**
 * Pure core Mode of Transport entity (zero cross-package dependencies).
 * Localized names live in i18n.TransportModeText.
 */
public final class TransportMode {

    private final TransportModeCode code;
    private final boolean maritime;

    public TransportMode(TransportModeCode code, boolean maritime) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.maritime = maritime;
    }

    public TransportModeCode getCode() { return code; }
    public boolean isMaritime() { return maritime; }

    @Override
    public String toString() {
        return "TransportMode[code=" + code.value() + ", maritime=" + maritime + "]";
    }
}
