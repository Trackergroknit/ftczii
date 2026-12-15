// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.subaccount.dto;

import com.exchange.user.identity.User;
import com.exchange.user.identity.UserStatus;
import java.time.Instant;

public record SubAccountView(Long id, String email, String label, boolean frozen, Instant createdAt) {

    public static SubAccountView of(User sub) {
        return new SubAccountView(sub.getId(), sub.getEmail(), sub.getName(),
                sub.getStatus() == UserStatus.SUSPENDED, sub.getCreatedAt());
    }
}
