// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.testsupport;

import com.exchange.spot.symbol.EnginePresence;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class TestEnginePresence extends EnginePresence {

    public static volatile boolean live = true;

    @Override
    public boolean isLive(int partition) {
        return live;
    }
}
