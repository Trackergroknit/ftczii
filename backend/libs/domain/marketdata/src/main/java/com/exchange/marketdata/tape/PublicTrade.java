// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.marketdata.tape;

import java.time.Instant;

public record PublicTrade(long sequence,
                          long price,
                          long quantity,
                          long quoteQuantity,
                          String takerSide,
                          Instant executedAt) {
}
