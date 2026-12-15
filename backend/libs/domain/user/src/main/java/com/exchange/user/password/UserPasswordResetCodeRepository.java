// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.user.password;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPasswordResetCodeRepository extends JpaRepository<UserPasswordResetCode, Long> {

    /** By user, never by code alone: six digits collide across a million values. */
    Optional<UserPasswordResetCode> findByUserIdAndUsedAtIsNull(Long userId);

    void deleteByUserIdAndUsedAtIsNull(Long userId);
}
