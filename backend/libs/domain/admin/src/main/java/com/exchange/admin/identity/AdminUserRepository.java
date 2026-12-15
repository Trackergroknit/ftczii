// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.identity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

    Optional<AdminUser> findByEmail(String email);
}
