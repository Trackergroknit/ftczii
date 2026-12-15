// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.marketdata.stream;

import java.util.Optional;

public interface WsChannel {

    String name();

    default void validate(Subscription subscription) {
    }

    default Optional<WsMessage<?>> initialFrame(Subscription subscription) {
        return Optional.empty();
    }
}
