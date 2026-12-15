// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.marketdata.ingest;

import com.exchange.marketdata.candle.Market;
import com.exchange.marketdata.depth.BookSide;
import java.util.List;

public interface LevelChangeSink {

    record LevelChange(Market market, String symbol, long sequence, BookSide side, long price, long quantity) {
    }

    void publish(List<LevelChange> changes);
}
