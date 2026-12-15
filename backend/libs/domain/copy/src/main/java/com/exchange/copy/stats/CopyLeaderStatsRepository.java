// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.copy.stats;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CopyLeaderStatsRepository extends JpaRepository<CopyLeaderStats, UUID> {
}
