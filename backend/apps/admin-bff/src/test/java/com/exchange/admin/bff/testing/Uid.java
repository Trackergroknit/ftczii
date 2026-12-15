// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.testing;

import java.util.concurrent.ThreadLocalRandom;

public final class Uid {

    private Uid() {
    }

    public static long next() {
        return ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L);
    }
}
