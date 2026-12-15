// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.mfa.dto;

import java.time.Instant;

public record MfaStatusView(boolean enabled, long recoveryCodesRemaining, Instant enabledAt) {
}
