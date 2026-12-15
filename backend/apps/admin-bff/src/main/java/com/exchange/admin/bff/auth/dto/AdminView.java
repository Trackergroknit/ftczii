// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.auth.dto;

import com.exchange.admin.identity.AdminRole;
import com.exchange.admin.identity.AdminUser;
import java.time.Instant;

public record AdminView(Long id, String email, AdminRole role, boolean totpEnrolled, Instant disabledAt, Instant createdAt) {

    public static AdminView of(AdminUser admin) {
        return new AdminView(admin.getId(), admin.getEmail(), admin.getRole(), admin.isTotpConfirmed(),
                admin.getDisabledAt(), admin.getCreatedAt());
    }
}
