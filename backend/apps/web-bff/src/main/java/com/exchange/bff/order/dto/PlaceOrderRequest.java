// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.order.dto;

import jakarta.validation.constraints.NotBlank;

public record PlaceOrderRequest(
        @NotBlank String symbol,
        @NotBlank String side,
        @NotBlank String orderType,
        String timeInForce,
        String price,
        String stopPrice,
        String quantity,
        String quoteOrderQty,
        String clientOrderId,
        String selfTradePreventionMode,
        Integer trailingDeltaBps) {
}
