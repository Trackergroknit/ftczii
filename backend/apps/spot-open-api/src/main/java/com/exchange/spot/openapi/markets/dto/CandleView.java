// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.markets.dto;

import com.exchange.common.money.Money;
import com.exchange.marketdata.candle.CandleBar;
import java.time.Instant;

public record CandleView(Instant openTime, String open, String high, String low, String close,
                         String volume, String quoteVolume, int tradeCount) {
    public static CandleView of(CandleBar b) {
        return new CandleView(b.openTime(), Money.toDecimal(b.open()), Money.toDecimal(b.high()),
                Money.toDecimal(b.low()), Money.toDecimal(b.close()), Money.toDecimal(b.volume()),
                Money.toDecimal(b.quoteVolume()), b.tradeCount());
    }
}
