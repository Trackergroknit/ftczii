// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.orders.dto;

public record CancelOrderResponse(String orderId, String status) {
    public static CancelOrderResponse canceling(String orderId) {
        return new CancelOrderResponse(orderId, "CANCELING");
    }
}
