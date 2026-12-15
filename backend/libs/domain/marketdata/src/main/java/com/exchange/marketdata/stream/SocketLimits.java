// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.marketdata.stream;

public record SocketLimits(int maxSubscriptionsPerConnection, int sendTimeLimitMs, int sendBufferLimitBytes) {
}
