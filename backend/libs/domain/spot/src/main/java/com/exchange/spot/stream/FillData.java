// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.stream;

import com.exchange.common.id.Ulid;
import com.exchange.common.money.Money;
import com.exchange.contracts.spot.v1.FillSettled;

public record FillData(String tradeId,
                       String orderId,
                       String symbol,
                       String price,
                       String quantity,
                       String quoteQuantity,
                       String side,
                       boolean isMaker,
                       String fee,
                       String feeAsset) {

    public static FillData of(FillSettled fill, String feeAssetSymbol) {
        return new FillData(Ulid.toUuid(fill.getTradeId().toByteArray()).toString(),
                Ulid.toUuid(fill.getOrderId().toByteArray()).toString(),
                fill.getSymbol(),
                Money.toDecimal(fill.getPrice()),
                Money.toDecimal(fill.getQuantity()),
                Money.toDecimal(fill.getQuoteQuantity()),
                fill.getSide().name().replace("SIDE_", ""),
                fill.getIsMaker(),
                Money.toDecimal(fill.getFee()),
                feeAssetSymbol);
    }
}
