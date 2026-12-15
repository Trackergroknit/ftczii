// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.audit.dto;

import java.time.Instant;
import java.util.List;

public final class AuditViews {

    private AuditViews() {
    }

    public record Entry(Long id, Long adminId, String adminEmail, String action, String targetType,
                        String targetId, String before, String after, String ipAddress, Instant createdAt) {
    }

    public record Page_(List<Entry> items, long total, int page, int size) {
    }
}
