// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.user.session;

public enum SessionRevokedReason {
    LOGOUT,
    EXPIRED,
    PASSWORD_CHANGED,
    REVOKED_BY_USER,
    REVOKED_BY_ADMIN,
    SUSPICIOUS_ACTIVITY
}
