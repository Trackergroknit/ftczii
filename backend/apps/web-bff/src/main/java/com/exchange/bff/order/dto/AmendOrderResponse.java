// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.order.dto;

public record AmendOrderResponse(String orderId, String status) {
    public static AmendOrderResponse amending(String orderId) {
        return new AmendOrderResponse(orderId, "AMENDING");
    }
}
