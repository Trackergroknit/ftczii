// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.dashboard.dto;

import java.time.Instant;
import java.util.List;

public final class DashboardViews {

    private DashboardViews() {
    }

    public record Compare(String today, String yesterday) {
    }

    public record Pair(String symbol, String quote, String volumeToday, String volumeYesterday,
                       long tradesToday) {
    }

    public record Dashboard(Instant asOf, Compare signups, Compare trades, Compare volume, Compare fees,
                            List<Pair> pairs) {
    }
}
