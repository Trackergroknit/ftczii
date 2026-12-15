// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.copy.leader;

public enum LeaderStatus {
    /** No longer written: staff approval was removed (V27). Kept because a stored value is never removed. */
    APPLIED,
    ACTIVE,
    SUSPENDED,
    /** No longer written, as {@link #APPLIED}. */
    REJECTED,
    CLOSED
}
