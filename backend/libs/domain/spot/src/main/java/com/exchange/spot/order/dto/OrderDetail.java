// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.order.dto;

import com.exchange.spot.order.SpotOrder;

public record OrderDetail(SpotOrder order, String symbol) {
}
