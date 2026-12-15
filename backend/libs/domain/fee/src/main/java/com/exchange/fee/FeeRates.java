// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.fee;

import com.exchange.common.money.Money;

/** Signed basis points; a negative maker rate is a rebate. */
public record FeeRates(int makerBps, int takerBps) {

    public long makerFeeOn(long notional) {
        return Money.applyBps(notional, makerBps);
    }

    public long takerFeeOn(long notional) {
        return Money.applyBps(notional, takerBps);
    }
}
