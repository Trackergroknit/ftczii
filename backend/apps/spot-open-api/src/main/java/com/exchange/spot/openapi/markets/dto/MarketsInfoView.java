// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.markets.dto;

import java.util.List;

public record MarketsInfoView(List<SymbolView> symbols, List<RateLimitView> rateLimits) {
    public record RateLimitView(String type, String window, int limit) {
    }
}
