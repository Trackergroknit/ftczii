// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.ws.depth;

import java.util.List;

public record DepthUpdateData(String symbol, long firstSequence, long lastSequence,
                              List<List<String>> bids, List<List<String>> asks) {
}
