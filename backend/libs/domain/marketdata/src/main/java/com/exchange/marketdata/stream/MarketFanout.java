// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.marketdata.stream;

import java.util.Set;

public interface MarketFanout {

    void broadcast(Subscription subscription, WsMessage<?> payload);

    Set<Subscription> watched(String channel);
}
