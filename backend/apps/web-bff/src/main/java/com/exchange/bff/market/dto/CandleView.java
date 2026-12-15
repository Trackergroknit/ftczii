// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.market.dto;

import com.exchange.common.money.Money;
import com.exchange.marketdata.candle.CandleBar;
import java.time.Instant;

public record CandleView(Instant openTime,
                         String open,
                         String high,
                         String low,
                         String close,
                         String volume,
                         String quoteVolume,
                         int tradeCount) {

    public static CandleView of(CandleBar bar) {
        return new CandleView(bar.openTime(),
                Money.toDecimal(bar.open()),
                Money.toDecimal(bar.high()),
                Money.toDecimal(bar.low()),
                Money.toDecimal(bar.close()),
                Money.toDecimal(bar.volume()),
                Money.toDecimal(bar.quoteVolume()),
                bar.tradeCount());
    }
}
